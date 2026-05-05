package org.example.baikiemtrathuchanh.controller;

import lombok.RequiredArgsConstructor;
import org.example.baikiemtrathuchanh.service.IWalletService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor

public class WalletController {

    private final IWalletService walletService;


    @GetMapping("/")
    public String getWallets(Model model) {
        model.addAttribute("wallets", walletService.findAll());
        return "list-wallet";
    }

    @GetMapping("/wallet/{id}")
    public String walletDetail(@PathVariable Long id, Model model) {
        model.addAttribute("wallet", walletService.getWalletById(id));
        model.addAttribute("transactions", walletService.getTransactionsByWallet(id));
        return "wallet-detail";
    }

    @GetMapping("/transfer")
    public String transferPage() {
        return "bank";
    }

    @PostMapping("/transfer")
    public String transfer(Long fromWalletId, Long toWalletId, Double amount) {
        try {
            walletService.transferMoney(fromWalletId, toWalletId, amount);
        } catch (Exception e) {
            walletService.saveSystemLog(e.getMessage());
        }
        return "redirect:/";
    }
}