package com.springboot.myPaymentWallet.dto;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Request object for transferring funds between two wallets")
public class TransferRequest {

    @Schema(description = "Source wallet ID", example = "12334", required = true)
    private Integer walletId;

    @Schema(description = "Destination wallet ID", example = "7888", required = true)
    private Integer toWalletId;

    @Schema(description = "Amount to transfer", example = "100.0", required = true, minimum = "0.01")
    private Double balance;

    // Constructors
    public TransferRequest() {}

    public TransferRequest(Integer walletId, Integer toWalletId, Double balance) {
        this.walletId = walletId;
        this.toWalletId = toWalletId;
        this.balance = balance;
    }

    // Getters and setters
    public Integer getWalletId() { return walletId; }
    public void setWalletId(Integer walletId) { this.walletId = walletId; }

    public Integer getToWalletId() { return toWalletId; }
    public void setToWalletId(Integer toWalletId) { this.toWalletId = toWalletId; }

    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }
}
