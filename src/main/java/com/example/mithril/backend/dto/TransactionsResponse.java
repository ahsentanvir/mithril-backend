package com.example.mithril.backend.dto;

import com.example.mithril.backend.model.Transaction;
import java.util.List;

public record TransactionsResponse(List<Transaction> transactions, Metadata metadata) {}
