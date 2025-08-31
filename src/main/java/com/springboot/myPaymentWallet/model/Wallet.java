package com.springboot.myPaymentWallet.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "wallets")
@Schema(description = "Wallet entity representing a user's digital wallet")
public class Wallet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique wallet identifier", example = "12334")
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @Schema(description = "Associated user")
    private User user;

    @ManyToOne
    @JoinColumn(name = "currency_id", nullable = false)
    @Schema(description = "Wallet currency")
    private Currency currency;

    @Column(nullable = false)
    @Schema(description = "Current wallet balance", example = "1000.0")
    private Double balance;

    @OneToMany(mappedBy = "wallet", cascade = CascadeType.ALL)
    @Schema(description = "List of transactions for this wallet")
    private List<Transaction> transactions;

    // Constructors
    public Wallet() {}

    public Wallet(User user, Currency currency, Double balance) {
        this.user = user;
        this.currency = currency;
        this.balance = balance;
    }

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Currency getCurrency() { return currency; }
    public void setCurrency(Currency currency) { this.currency = currency; }

    public Double getBalance() { return balance; }
    public void setBalance(Double balance) { this.balance = balance; }

    public List<Transaction> getTransactions() { return transactions; }
    public void setTransactions(List<Transaction> transactions) { this.transactions = transactions; }
}
