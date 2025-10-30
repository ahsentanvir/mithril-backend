package com.example.mithril.backend.controller;

import com.example.mithril.backend.dto.TransactionsResponse;
import com.example.mithril.backend.dto.WalletsResponse;
import com.example.mithril.backend.service.WalletService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
@CrossOrigin
public class WalletController {

    private final WalletService service;

    public WalletController(WalletService service) {
        this.service = service;
    }

    @GetMapping({"/api/v1/wallets", "/api//v1/wallets"})
    public ResponseEntity<WalletsResponse> getWallets() {
        return ResponseEntity.ok(service.getWallets());
    }

    @GetMapping({"/api/v1/wallets/{walletId}/transactions", "/api//v1/wallets/{walletId}/transactions"})
    public ResponseEntity<TransactionsResponse> getTransactions(@PathVariable String walletId) {
        return ResponseEntity.ok(service.getTransactions(walletId));
    }
}
