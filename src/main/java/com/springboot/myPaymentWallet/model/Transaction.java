package com.springboot.myPaymentWallet.model;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "transactions")
@Schema(description = "Transaction entity representing fund transfers")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique transaction identifier", example = "767788")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "wallet_id", nullable = false)
    @Schema(description = "Associated wallet")
    private Wallet wallet;

    @Column(nullable = false)
    @Schema(description = "Transaction status", example = "COMPLETED")
    private String status;

    @Column(nullable = false)
    @Schema(description = "Transaction amount", example = "100.0")
    private Double amount;

    @Column(nullable = false)
    @Schema(description = "Transaction date", example = "2025-08-23")
    private LocalDate date;

    @Column(nullable = false)
    @Schema(description = "Transaction time", example = "21:30:00")
    private LocalTime time;

    // Constructors
    public Transaction() {}

    public Transaction(Wallet wallet, String status, Double amount, LocalDate date, LocalTime time) {
        this.wallet = wallet;
        this.status = status;
        this.amount = amount;
        this.date = date;
        this.time = time;
    }

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Wallet getWallet() { return wallet; }
    public void setWallet(Wallet wallet) { this.wallet = wallet; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public LocalTime getTime() { return time; }
    public void setTime(LocalTime time) { this.time = time; }
}


