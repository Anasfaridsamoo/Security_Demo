package com.security.demo.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "customer")
@Getter
@Setter
@NoArgsConstructor
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "client_id")
    private Integer clientId;

    @Column(name = "display_name", length = 100)
    private String displayName;

    @Column(nullable = false, length = 1)
    private String gender;

    @Column(name = "birth_date", nullable = false)
    private LocalDate birthDate;

    @Column(name = "district_id", nullable = false)
    private Integer districtId;

    @Column(name = "account_id")
    private Integer accountId;

    @Column(name = "account_created")
    private LocalDate accountCreated;

    @Column(name = "statement_freq")
    private String statementFreq;

    @Column(name = "inactivity_probability", precision = 10, scale = 8)
    private BigDecimal inactivityProbability;

    @Column(name = "risk_category", length = 20)
    private String riskCategory;

    @Column(name = "predicted_inactivity")
    private Boolean predictedInactivity;

    @Column(name = "last_prediction_at")
    private LocalDateTime lastPredictionAt;
}
