package com.example.mithril.backend.service;

import com.example.mithril.backend.dao.MockDataRepository;
import com.example.mithril.backend.dto.Metadata;
import com.example.mithril.backend.dto.TransactionsResponse;
import com.example.mithril.backend.dto.WalletsResponse;
import com.example.mithril.backend.model.Transaction;
import com.example.mithril.backend.model.Wallet;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WalletService {

    private final MockDataRepository repo;

    public WalletService(MockDataRepository repo) {
        this.repo = repo;
    }

    public WalletsResponse getWallets() {
        List<Wallet> wallets = repo.findAllWallets();
        return new WalletsResponse(wallets, new Metadata(null));
    }

    public TransactionsResponse getTransactions(String walletId) {
        List<Transaction> txs = repo.findTransactionsByWalletId(walletId);
        String lastSeen = txs.isEmpty() ? null : txs.getLast().createdAt();
        return new TransactionsResponse(txs, new Metadata(lastSeen));
    }
}
