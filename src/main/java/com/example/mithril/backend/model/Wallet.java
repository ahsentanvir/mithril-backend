package com.example.mithril.backend.model;

public record Wallet(
    String walletId,
    long balance,
    String tokenType,
    String createdAt,
    String parentId,
    String walletType
) {}
