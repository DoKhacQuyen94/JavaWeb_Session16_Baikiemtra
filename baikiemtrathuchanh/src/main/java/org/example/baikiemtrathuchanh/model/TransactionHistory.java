package org.example.baikiemtrathuchanh.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "transactionHistory")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class TransactionHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;
    @ManyToOne
    @JoinColumn(name = "wallet_id")
    private Wallet wallet;
}
