package dev.hexsia.springjdbcwalletengine.service;

import dev.hexsia.springjdbcwalletengine.model.LedgerEntry;
import dev.hexsia.springjdbcwalletengine.model.LedgerTransaction;
import dev.hexsia.springjdbcwalletengine.model.TransferRequest;
import dev.hexsia.springjdbcwalletengine.model.Wallet;
import dev.hexsia.springjdbcwalletengine.repository.EntryRepository;
import dev.hexsia.springjdbcwalletengine.repository.TransactionRepository;
import dev.hexsia.springjdbcwalletengine.repository.WalletRepository;

import org.springframework.stereotype.Service;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.transaction.annotation.Transactional;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TransferService {
    private final WalletRepository walletRepository;
    private final TransactionRepository transactionRepository;
    private final EntryRepository entryRepository;
    private final StringRedisTemplate redisTemplate;

    public TransferService(
            WalletRepository walletRepository,
            TransactionRepository transactionRepository,
            EntryRepository entryRepository,
            StringRedisTemplate redisTemplate
    ) {
        this.walletRepository = walletRepository;
        this.entryRepository = entryRepository;
        this.transactionRepository = transactionRepository;
        this.redisTemplate = redisTemplate;
    }

    @Transactional
    public void executeTransfer(TransferRequest transferRequest) {
        // Idempotency Check w/ redis
        String redisKey = "idempotency:" + transferRequest.idempotencyKey();
        Boolean isNewRequest = redisTemplate.opsForValue().setIfAbsent(redisKey, "PROCESSING", Duration.ofMinutes(10));

        if (Boolean.FALSE.equals(isNewRequest)){
            String status = redisTemplate.opsForValue().get(redisKey);
            if ("COMPLETED".equals(status)) { return; }
            throw new RuntimeException("Duplicate transaction detected or in progress.");
        }
        try {
            // Deadlock Prevention
            UUID firstId = transferRequest.senderWalletId().compareTo(transferRequest.receiverWalletId()) < 0 ?
                    transferRequest.senderWalletId() : transferRequest.receiverWalletId();
            UUID secondId = firstId.equals(transferRequest.senderWalletId()) ?
                    transferRequest.receiverWalletId() : transferRequest.senderWalletId();

            // Locking and Fetching
            Wallet firstWallet = walletRepository.findByIdWithLock(firstId).orElseThrow(
                    () -> new RuntimeException("Wallet not found: " + firstId));
            Wallet secondWallet = walletRepository.findByIdWithLock(secondId).orElseThrow(
                    () -> new RuntimeException("Wallet not found: " + secondId));

            // Check who is sender and receiver
            Wallet sender = firstWallet.id().equals(transferRequest.senderWalletId()) ? firstWallet : secondWallet;
            Wallet receiver = firstWallet.id().equals(transferRequest.receiverWalletId()) ? firstWallet : secondWallet;

            // Validation
            if (sender.balance().compareTo(transferRequest.amount()) < 0) {
                throw new RuntimeException("Insufficient funds in sender wallet.");
            }
            if (!sender.currency().equals(receiver.currency())) {
                throw new RuntimeException("Currency mismatch.");
            }

            // Update Balance
            boolean senderUpdated = walletRepository.updateBalance(
                    sender.id(), sender.balance().subtract(transferRequest.amount()), sender.version());
            boolean receiverUpdated = walletRepository.updateBalance(
                    receiver.id(), receiver.balance().add(transferRequest.amount()), receiver.version());

            if (!senderUpdated || !receiverUpdated) {
                throw new RuntimeException("Concurrent modification detected, please retry.");
            }

            // Record Ledger Transaction
            UUID txId = UUID.randomUUID();
            LedgerTransaction tx = new LedgerTransaction(txId, "TRANSFER", "SUCCESS", transferRequest.idempotencyKey(), transferRequest.notes(), LocalDateTime.now());
            transactionRepository.saveTransaction(tx);

            // Record Ledger Entry
            LedgerEntry debit = new LedgerEntry(UUID.randomUUID(), txId, sender.id(), transferRequest.amount().negate(), "DEBIT", LocalDateTime.now());
            LedgerEntry credit = new LedgerEntry(UUID.randomUUID(), txId, receiver.id(), transferRequest.amount(), "CREDIT", LocalDateTime.now());
            entryRepository.saveEntry(List.of(debit, credit));

            // Finalize Idempotency
            redisTemplate.opsForValue().set(redisKey, "COMPLETED", Duration.ofMinutes(10));
        } catch (Exception e) {
            redisTemplate.delete(redisKey);
            throw e;
        }
    }
}
