package com.springboot.myPaymentWallet.repository;

import com.springboot.myPaymentWallet.model.Transaction;
import com.springboot.myPaymentWallet.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    List<Transaction> findByWallet(Wallet wallet);
    List<Transaction> findByWalletOrderByDateDescTimeDesc(Wallet wallet);
}
