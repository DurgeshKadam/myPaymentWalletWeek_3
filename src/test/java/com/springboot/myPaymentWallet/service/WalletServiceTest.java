package com.springboot.myPaymentWallet.service;

import com.springboot.myPaymentWallet.dto.AddBalanceRequest;
import com.springboot.myPaymentWallet.dto.TransferRequest;
import com.springboot.myPaymentWallet.model.Currency;
import com.springboot.myPaymentWallet.model.Transaction;
import com.springboot.myPaymentWallet.model.User;
import com.springboot.myPaymentWallet.model.Wallet;
import com.springboot.myPaymentWallet.repository.TransactionRepository;
import com.springboot.myPaymentWallet.repository.WalletRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class WalletServiceTest {

    @Mock
    private WalletRepository walletRepository;

    @Mock
    private TransactionRepository transactionRepository;

    @InjectMocks
    private WalletService walletService;

    private User testUser;
    private Currency testCurrency;
    private Wallet testWallet;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        testUser = new User();
        testUser.setId(1);
        testUser.setUsername("testUser");

        testCurrency = new Currency();
        testCurrency.setId(1);
        testCurrency.setName("Rupees");
        testCurrency.setAbbreviation("Rs");

        testWallet = new Wallet();
        testWallet.setId(1);
        testWallet.setUser(testUser);
        testWallet.setCurrency(testCurrency);
        testWallet.setBalance(1000.0);
    }

    @Test
    void testAddBalanceSuccess() throws Exception {
        // Given
        AddBalanceRequest request = new AddBalanceRequest();
        request.setWalletId(1);
        request.setAmount(500.0);

        when(walletRepository.findById(1)).thenReturn(Optional.of(testWallet));
        when(walletRepository.save(any(Wallet.class))).thenReturn(testWallet);
        when(transactionRepository.save(any(Transaction.class))).thenReturn(new Transaction());

        // When
        Wallet result = walletService.addBalance(request);

        // Then
        assertNotNull(result);
        assertEquals(1500.0, result.getBalance());
        verify(walletRepository, times(1)).findById(1);
        verify(walletRepository, times(1)).save(testWallet);
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void testAddBalanceWalletNotFound() {
        // Given
        AddBalanceRequest request = new AddBalanceRequest();
        request.setWalletId(999);
        request.setAmount(500.0);

        when(walletRepository.findById(999)).thenReturn(Optional.empty());

        // When & Then
        Exception exception = assertThrows(Exception.class, () -> {
            walletService.addBalance(request);
        });

        assertEquals("Wallet not found", exception.getMessage());
        verify(walletRepository, times(1)).findById(999);
        verify(walletRepository, never()).save(any());
        verify(transactionRepository, never()).save(any());
    }

    @Test
    void testTransferSuccess() throws Exception {
        // Given
        Wallet sourceWallet = new Wallet();
        sourceWallet.setId(1);
        sourceWallet.setBalance(1000.0);

        Wallet destWallet = new Wallet();
        destWallet.setId(2);
        destWallet.setBalance(500.0);

        TransferRequest request = new TransferRequest();
        request.setWalletId(1);
        request.setToWalletId(2);
        request.setBalance(200.0);

        when(walletRepository.findById(1)).thenReturn(Optional.of(sourceWallet));
        when(walletRepository.findById(2)).thenReturn(Optional.of(destWallet));
        when(transactionRepository.save(any(Transaction.class))).thenReturn(createMockTransaction(1));

        // When
        Integer transactionId = walletService.transfer(request);

        // Then
        assertNotNull(transactionId);
        assertEquals(800.0, sourceWallet.getBalance());
        assertEquals(700.0, destWallet.getBalance());
        verify(walletRepository, times(2)).save(any(Wallet.class));
        verify(transactionRepository, times(1)).save(any(Transaction.class));
    }

    @Test
    void testTransferInsufficientBalance() {
        // Given
        Wallet sourceWallet = new Wallet();
        sourceWallet.setId(1);
        sourceWallet.setBalance(50.0);

        Wallet destWallet = new Wallet();
        destWallet.setId(2);
        destWallet.setBalance(500.0);

        TransferRequest request = new TransferRequest();
        request.setWalletId(1);
        request.setToWalletId(2);
        request.setBalance(100.0);

        when(walletRepository.findById(1)).thenReturn(Optional.of(sourceWallet));
        when(walletRepository.findById(2)).thenReturn(Optional.of(destWallet));

        // When & Then
        Exception exception = assertThrows(Exception.class, () -> {
            walletService.transfer(request);
        });

        assertEquals("Insufficient balance. Kindly review your balance.", exception.getMessage());
        verify(transactionRepository, times(1)).save(any(Transaction.class)); // Failed transaction logged
    }

    private Transaction createMockTransaction(Integer id) {
        Transaction transaction = new Transaction();
        transaction.setId(id);
        return transaction;
    }
}
