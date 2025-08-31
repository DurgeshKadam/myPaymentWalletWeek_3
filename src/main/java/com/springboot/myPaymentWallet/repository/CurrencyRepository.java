package com.springboot.myPaymentWallet.repository;

import com.springboot.myPaymentWallet.model.Currency;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CurrencyRepository extends JpaRepository<Currency, Integer> {
    Optional<Currency> findByAbbreviation(String abbreviation);
}