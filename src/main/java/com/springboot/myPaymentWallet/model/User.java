package com.springboot.myPaymentWallet.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
@Schema(description = "User entity representing a wallet account holder")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique user identifier", example = "1223")
    private Integer id;

    @Column(unique = true, nullable = false)
    @Schema(description = "Unique username", example = "John")
    private String username;

    @Column(nullable = false)
    @Schema(description = "Encrypted user password")
    private String password;

    @Column(name = "email_id", nullable = false)
    @Schema(description = "User email address", example = "JohnRobert@gmail.com")
    private String emailId;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    @Schema(description = "List of wallets associated with this user")
    private List<Wallet> wallets;

    // Constructors
    public User() {}

    public User(String username, String password, String emailId) {
        this.username = username;
        this.password = password;
        this.emailId = emailId;
    }

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getEmailId() { return emailId; }
    public void setEmailId(String emailId) { this.emailId = emailId; }

    public List<Wallet> getWallets() { return wallets; }
    public void setWallets(List<Wallet> wallets) { this.wallets = wallets; }
}
