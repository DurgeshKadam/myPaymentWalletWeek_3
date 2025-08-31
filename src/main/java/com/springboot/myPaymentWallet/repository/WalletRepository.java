package com.springboot.myPaymentWallet.repository;

import com.springboot.myPaymentWallet.model.User;
import com.springboot.myPaymentWallet.model.Wallet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WalletRepository extends JpaRepository<Wallet, Integer> {
    Optional<Wallet> findByUser(User user);
    List<Wallet> findAllByUser(User user);
    Optional<Wallet> findByUserId(Integer userId);
}
