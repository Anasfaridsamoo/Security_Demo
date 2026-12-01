
package com.security.demo.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "customer_transaction")
@Getter
@Setter
@NoArgsConstructor
public class CustomerTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "transaction_id")
    private Long transactionId;

    @Column(name = "client_id", nullable = false)
    private Integer clientId;

    @Column(name = "transaction_date", nullable = false)
    private LocalDate transactionDate;

    @Column(name = "transaction_type", nullable = false, length = 30)
    private String transactionType;

    @Column(length = 100)
    private String operation;

    @Column(nullable = false, precision = 18, scale = 4)
    private BigDecimal amount;

    @Column(nullable = false, precision = 18, scale = 4)
    private BigDecimal balance;

    @Column(name = "k_symbol", length = 100)
    private String kSymbol;

    @Column(length = 100)
    private String bank;

    @Column(name = "counterparty_account", length = 50)
    private String counterpartyAccount;

    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
