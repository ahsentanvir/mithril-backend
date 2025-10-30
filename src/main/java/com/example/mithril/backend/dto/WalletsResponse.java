package com.example.mithril.backend.dto;

import com.example.mithril.backend.model.Wallet;
import java.util.List;

public record WalletsResponse(List<Wallet> wallets, Metadata metadata) {}
