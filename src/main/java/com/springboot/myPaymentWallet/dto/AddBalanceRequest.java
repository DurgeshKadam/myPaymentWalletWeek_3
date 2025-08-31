package com.springboot.myPaymentWallet.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request object for adding balance to a specific wallet")
public class AddBalanceRequest {

    @Schema(description = "Target wallet ID", example = "12334", required = true)
    private Integer walletId;

    @Schema(description = "Amount to add (must be positive)", example = "500.0", required = true, minimum = "0.01")
    private Double amount;

    // Constructors
    public AddBalanceRequest() {}

    public AddBalanceRequest(Integer walletId, Double amount) {
        this.walletId = walletId;
        this.amount = amount;
    }

    // Getters and setters
    public Integer getWalletId() { return walletId; }
    public void setWalletId(Integer walletId) { this.walletId = walletId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }
}

