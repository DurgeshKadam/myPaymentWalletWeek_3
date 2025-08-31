package com.springboot.myPaymentWallet.service;

import com.springboot.myPaymentWallet.dto.AddBalanceRequest;
import com.springboot.myPaymentWallet.dto.TransferRequest;
import com.springboot.myPaymentWallet.model.Transaction;
import com.springboot.myPaymentWallet.model.Wallet;
import com.springboot.myPaymentWallet.repository.TransactionRepository;
import com.springboot.myPaymentWallet.repository.WalletRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class WalletService {

    @Autowired
    private WalletRepository walletRepository;
    @Autowired
    private TransactionRepository transactionRepository;

    @Transactional
    public Wallet addBalance(AddBalanceRequest req) throws Exception {
        Wallet wallet = walletRepository.findById(req.getWalletId()).orElseThrow(() -> new Exception("Wallet not found"));
        wallet.setBalance(wallet.getBalance() + req.getAmount());
        walletRepository.save(wallet);

        Transaction txn = new Transaction();
        txn.setWallet(wallet);
        txn.setStatus("SUCCESS");
        txn.setAmount(req.getAmount());
        txn.setDate(LocalDate.now());
        txn.setTime(LocalTime.now());
        transactionRepository.save(txn);
        return wallet;
    }

    public Wallet getWallet(Integer walletId) throws Exception {
        return walletRepository.findById(walletId).orElseThrow(() -> new Exception("Wallet not found"));
    }

    // For getting by userId
    public Wallet getWalletByUserId(Integer userId) throws Exception {
        return walletRepository.findAll().stream()
                .filter(w -> w.getUser().getId().equals(userId))
                .findFirst()
                .orElseThrow(() -> new Exception("Wallet not found"));
    }

    @Transactional
    public Integer transfer(TransferRequest req) throws Exception {
        Wallet sourceWallet = walletRepository.findById(req.getWalletId()).orElseThrow(() -> new Exception("Source wallet not found"));
        Wallet destWallet = walletRepository.findById(req.getToWalletId()).orElseThrow(() -> new Exception("Destination wallet not found"));

        if (sourceWallet.getBalance() < req.getBalance()) {
            Transaction txn = new Transaction();
            txn.setWallet(sourceWallet);
            txn.setStatus("FAILED");
            txn.setAmount(req.getBalance());
            txn.setDate(LocalDate.now());
            txn.setTime(LocalTime.now());
            transactionRepository.save(txn);
            throw new Exception("Insufficient balance. Kindly review your balance.");
        }

        sourceWallet.setBalance(sourceWallet.getBalance() - req.getBalance());
        destWallet.setBalance(destWallet.getBalance() + req.getBalance());

        walletRepository.save(sourceWallet);
        walletRepository.save(destWallet);

        Transaction txn = new Transaction();
        txn.setWallet(sourceWallet);
        txn.setStatus("SUCCESS");
        txn.setAmount(req.getBalance());
        txn.setDate(LocalDate.now());
        txn.setTime(LocalTime.now());
        transactionRepository.save(txn);

        return txn.getId(); // return transaction id for reference
    }
}

