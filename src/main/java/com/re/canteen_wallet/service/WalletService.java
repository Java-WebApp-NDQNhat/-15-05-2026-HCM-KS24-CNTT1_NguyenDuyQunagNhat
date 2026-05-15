package com.re.canteen_wallet.service;

import com.re.canteen_wallet.model.entity.Wallet;
import com.re.canteen_wallet.repository.WalletRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {
    @Autowired
    private WalletRepository repository;

    @Transactional
    public void transferMoney(Long fromWalletId, Long toWalletId, Double amount) {
        Wallet fromWallet = repository.findById(fromWalletId).orElseThrow(() -> new RuntimeException("Không thấy ví!!"));
        fromWallet.setBalance(fromWallet.getBalance() - amount);
        repository.save(fromWallet);

        // b. Chèn thêm một đoạn code giả lập quăng lỗi RuntimeException
        //ngay sau khi Ví A vừa bị trừ tiền

        if (true) {
            throw new RuntimeException("error!!");
        }

        Wallet toWallet = repository.findById(toWalletId).orElseThrow(() -> new RuntimeException("Không thấy ví!!!"));
        toWallet.setBalance(toWallet.getBalance() + amount);
        repository.save(toWallet);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void saveSystemLog(String message) {
        System.out.println("Log: " + message);
    }
}
