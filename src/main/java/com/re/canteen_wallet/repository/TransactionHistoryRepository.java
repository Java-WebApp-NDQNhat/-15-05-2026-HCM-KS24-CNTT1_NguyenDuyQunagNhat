package com.re.canteen_wallet.repository;

import com.re.canteen_wallet.model.entity.TransactionHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface TransactionHistoryRepository extends JpaRepository<TransactionHistory, Long> {
    Page<TransactionHistory> findByWalletId(Long walletId, Pageable pageable);

    @Query("SELECT t FROM TransactionHistory t WHERE t.transactionMoney > :amount")
    Page<TransactionHistory> findByTransactionMoneyGreaterThan(Double amount, Pageable pageable);
}
