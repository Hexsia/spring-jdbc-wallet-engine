package dev.hexsia.springjdbcwalletengine.controller;

import dev.hexsia.springjdbcwalletengine.model.CreateWalletRequest;
import dev.hexsia.springjdbcwalletengine.model.CreateWalletResponse;
import dev.hexsia.springjdbcwalletengine.service.WalletService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/wallets")
public class WalletController {
    private final WalletService walletService;

    public WalletController(WalletService walletService) { this.walletService = walletService; }

    @PostMapping
    public ResponseEntity<CreateWalletResponse> executeCreateWallet(@RequestBody CreateWalletRequest request) {
        // Hand request to service
        CreateWalletResponse response = walletService.createWallet(request);
        // Success response
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateWalletResponse> getWallet(@PathVariable UUID id) {
        CreateWalletResponse response = walletService.getWallet(id);
        return ResponseEntity.ok(response);
    }


}
