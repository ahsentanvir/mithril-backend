package com.example.mithril.backend.model;

public record Transaction(
    String transactionId,
    String payer,
    String payerWalletId,
    String payee,
    String payeeWalletId,
    String amount,
    String tokenType,
    String status,
    String createdAt,
    String transactionType,
    String externalReference,
    String lastModifiedAt,
    String failureReason
) {}
