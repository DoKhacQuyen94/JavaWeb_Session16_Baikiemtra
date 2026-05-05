package org.example.baikiemtrathuchanh.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.baikiemtrathuchanh.model.TransactionHistory;
import org.example.baikiemtrathuchanh.model.Wallet;
import org.example.baikiemtrathuchanh.repository.TransactionHistoryRepository;
import org.example.baikiemtrathuchanh.repository.WalletRepository;
import org.example.baikiemtrathuchanh.service.IWalletService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WalletService implements IWalletService {

    private final TransactionHistoryRepository transactionHistoryRepository;
    private final WalletRepository walletRepository;

    @Override
    public List<Wallet> findAll() {
        return walletRepository.findAll();
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void transferMoney(Long fromWalletId, Long toWalletId, Double amount) {

        Wallet fromWallet = walletRepository.findById(fromWalletId).orElseThrow();

        if(fromWallet.getBalance() >= amount){
            fromWallet.setBalance(fromWallet.getBalance() - amount);
            walletRepository.save(fromWallet);
        }
        if (true) {
            throw new RuntimeException("Lỗi giữa chừng!");
        }

        Wallet toWallet = walletRepository.findById(toWalletId).orElseThrow();

        toWallet.setBalance(toWallet.getBalance()+ amount);
        walletRepository.save(toWallet);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void saveSystemLog(String message) {
        System.out.println("LOG: " + message);
    }

    @Override
    public Wallet getWalletById(Long id) {
        return walletRepository.findById(id).orElseThrow();
    }

    @Override
    public Page<TransactionHistory> getTransactionsByWallet(Long walletId) {
        Pageable pageable = PageRequest.of(0, 10);
        return transactionHistoryRepository.findByWalletId(walletId,pageable);
    }
}
