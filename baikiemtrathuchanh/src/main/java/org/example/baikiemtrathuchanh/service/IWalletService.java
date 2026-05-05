package org.example.baikiemtrathuchanh.service;

import org.example.baikiemtrathuchanh.model.TransactionHistory;
import org.example.baikiemtrathuchanh.model.Wallet;
import org.springframework.data.domain.Page;

import java.util.List;

public interface IWalletService {
    void transferMoney(Long fromWalletId, Long toWalletId,Double amount);
    void saveSystemLog(String message);
    List<Wallet> findAll();
    Wallet getWalletById(Long id);
    Page<TransactionHistory> getTransactionsByWallet(Long walletId);
}
