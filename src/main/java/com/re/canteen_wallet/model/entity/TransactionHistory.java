package com.re.canteen_wallet.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data @Setter @Getter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "transaction_money")
    private Double transactionMoney;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;
}
