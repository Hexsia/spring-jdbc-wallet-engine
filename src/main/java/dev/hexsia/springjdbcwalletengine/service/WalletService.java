package dev.hexsia.springjdbcwalletengine.service;

import dev.hexsia.springjdbcwalletengine.model.CreateWalletRequest;
import dev.hexsia.springjdbcwalletengine.model.CreateWalletResponse;
import dev.hexsia.springjdbcwalletengine.repository.UserRepository;
import dev.hexsia.springjdbcwalletengine.repository.WalletRepository;
import dev.hexsia.springjdbcwalletengine.model.Wallet;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class WalletService {
    private final UserRepository userRepository;
    private final WalletRepository walletRepository;

    public WalletService(UserRepository userRepository, WalletRepository walletRepository) {
        this.userRepository = userRepository;
        this.walletRepository = walletRepository;
    }

    // Create Wallet
    public CreateWalletResponse createWallet(CreateWalletRequest walletRequest) {

        userRepository.findById(walletRequest.userId()).orElseThrow(
                () -> new RuntimeException("User ID not found: " + walletRequest.userId())
        );

        UUID uid = UUID.randomUUID();
        Wallet newWallet = new Wallet(uid, walletRequest.userId(), new BigDecimal("1000.00"), walletRequest.currency(), 0, LocalDateTime.now());
        // Interact with Repository
        walletRepository.saveWallet(newWallet);
        return new CreateWalletResponse(newWallet.id(), newWallet.userId(), newWallet.balance(), newWallet.currency(), newWallet.createdAt());
    }

    // Get Wallet
    public CreateWalletResponse getWallet(UUID id) {
        Wallet wallet = walletRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Wallet not found.")
        );
        return new CreateWalletResponse(wallet.id(), wallet.userId(), wallet.balance(), wallet.currency(), wallet.createdAt());
    }

}
