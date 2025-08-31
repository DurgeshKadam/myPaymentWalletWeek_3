package com.springboot.myPaymentWallet.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "currencies")
@Schema(description = "Currency entity representing different currency types")
public class Currency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Unique currency identifier", example = "1")
    private Integer id;

    @Column(nullable = false)
    @Schema(description = "Currency name", example = "Indian Rupee")
    private String name;

    @Column(nullable = false, unique = true)
    @Schema(description = "Currency abbreviation", example = "Rs")
    private String abbreviation;

    @OneToMany(mappedBy = "currency", cascade = CascadeType.ALL)
    @Schema(description = "List of wallets using this currency")
    private List<Wallet> wallets;

    // Constructors
    public Currency() {}

    public Currency(String name, String abbreviation) {
        this.name = name;
        this.abbreviation = abbreviation;
    }

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAbbreviation() { return abbreviation; }
    public void setAbbreviation(String abbreviation) { this.abbreviation = abbreviation; }

    public List<Wallet> getWallets() { return wallets; }
    public void setWallets(List<Wallet> wallets) { this.wallets = wallets; }
}
