package com.example.mithril.backend.dao;

import com.example.mithril.backend.model.Transaction;
import com.example.mithril.backend.model.Wallet;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class MockDataRepository {

    private final List<Wallet> wallets = new ArrayList<>();
    private final Map<String, List<Transaction>> transactionsByWallet = new HashMap<>();

    public MockDataRepository() {
        // Wallets
        wallets.add(new Wallet("FACEB00C5A5A5A", 100230, "AED", "2025-05-15T11:47:24.476617Z", null, "LFI"));
        wallets.add(new Wallet("CAFEBABE0000FF", 4000, "AED", "2025-05-15T08:42:43.224228Z", null, "RETAIL"));

        // Transactions for FACEB00C5A5A5A
        transactionsByWallet.put("FACEB00C5A5A5A", new ArrayList<>(Arrays.asList(
                new Transaction("tx-debit-alice", "spiffe://r3.com/alice", "e590184a-0993-450e-a6e8-b11b6b8f0c3e", "spiffe://r3.com/bob", "0f1d1527-4a07-4ca6-b3a2", "120.00", "AED", "SUCCESS", "2025-05-10T08:00:00Z", "RETAIL_TRANSFER", "REF-003", "2025-05-10T08:00:00Z", null),
                new Transaction("tx-credit-from-alice", "spiffe://r3.com/alice", "0f1d1527-4a07-4ca6-b3a2-d9c8d5131fdf", "spiffe://r3.com/bob", "e590184a-0993-450e-a6e8-b11b6b8f0c3e", "300.00", "AED", "FAILED", "2025-05-10T09:00:00Z", "MERCHANT_PAYMENTS", "REF-003", "2025-05-10T08:00:00Z", null),
                new Transaction("tx-debit-bob", "spiffe://r3.coc/alice", "0f1d1527-4a07-4ca6-b3a2-d9c8d5131fdf", "spiffe://r3.com/bob", "e590184a-0993-450e-a6e8-b11b6b8f0c3e", "85.00", "AED", "SUCCESS", "2025-05-10T10:00:00Z", "TOP_UP", "REF-003", "2025-05-10T08:00:00Z", null),
                new Transaction("tx-credit-from-bob", "spiffe://r3.com/alice", "0f1d1527-4a07-4ca6-b3a2-d9c8d5131fdf", "spiffe://r3.com/bob", "e590184a-0993-450e-a6e8-b11b6b8f0c3e", "200.00", "AED", "SUCCESS", "2025-05-10T11:00:00Z", "TOP_UP", "REF-003", "2025-05-10T08:00:00Z", null),
                new Transaction("tx-credit-from-issuer", "spiffe://r3.com/issuer", "0f1d1527-4a07-4ca6-b3a2-d9c8d5131fdf", "spiffe://r3.com/bob", "e590184a-0993-450e-a6e8-b11b6b8f0c3e", "1000.00", "AED", "COMPLETED", "2025-05-10T12:00:00Z", "WITHDRAWAL", "REF-003", "2025-05-10T08:00:00Z", null),
                new Transaction("tx-fallback", "spiffe://r3.com/alice", "e590184a-0993-450e-a6e8-b11b6b8f0c3e", "spiffe://r3.com/bob", "0f1d1527-4a07-4ca6-b3a2-d9c8d5131fdf", "99.99", "AED", "SUCCESS", "2025-05-10T13:00:00Z", "MERCHANT_PAYMENTS", "REF-003", "2025-05-10T08:00:00Z", null)
        )));

        // Transactions for CAFEBABE0000FF
        transactionsByWallet.put("CAFEBABE0000FF", new ArrayList<>(Arrays.asList(
                new Transaction("tx-debit-carol", "spiffe://r3.com/alice", "e590184a-0993-450e-a6e8-b11b6b8f0c3e", "spiffe://r3.com/bob", "a1b2c3d4-5e6f-7a8b-9c0d-e1f2a3b4c5d6", "50.50", "AED", "SUCCESS", "2025-05-11T14:00:00Z", "RETAIL_TRANSFER", "REF-004", "2025-05-11T14:00:00Z", null),
                new Transaction("tx-credit-to-carol", "spiffe://r3.com/alice", "f6e5d4c3-b2a1-0d9c-8b7a-6f5e4d3c2b1a", "spiffe://r3.com/bob", "0f1d1527-4a07-4ca6-b3a2-d9c8d5131fdf", "75.00", "AED", "SUCCESS", "2025-05-11T15:00:00Z", "TOP_UP", "REF-005", "2025-05-11T15:00:00Z", null),
                new Transaction("tx-failed-payment", "spiffe://r3.com/alice", "0f1d1527-4a07-4ca6-b3a2-d9c8d5131fdf", "spiffe://r3.com/bob", "98765432-10ab-cdef-0000-111122223333", "15.99", "AED", "FAILED", "2025-05-11T16:00:00Z", "MERCHANT_PAYMENTS", "REF-006", "2025-05-11T16:00:00Z", "INSUFFICIENT_FUNDS")
        )));
    }

    public List<Wallet> findAllWallets() {
        return Collections.unmodifiableList(wallets);
    }

    public List<Transaction> findTransactionsByWalletId(String walletId) {
        return transactionsByWallet.getOrDefault(walletId, Collections.emptyList());
    }
}
