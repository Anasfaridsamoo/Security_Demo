
package com.security.demo.Service.impl;

import com.security.demo.Dto.Request.CustomerFeaturesRequest;
import com.security.demo.Entity.CustomerTransaction;
import com.security.demo.Repository.CustomerRepo;
import com.security.demo.Repository.CustomerTransactionRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerFeatureService {

    private final CustomerRepo customerRepo;
    private final CustomerTransactionRepo transactionRepo;


    public CustomerFeaturesRequest calculateFeatures(Integer clientId) {
        return calculateFeatures(clientId, LocalDate.now());
    }

    public CustomerFeaturesRequest calculateFeatures(
            Integer clientId,
            LocalDate snapshotDate
    ) {

        if (snapshotDate == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Snapshot date is required"
            );
        }

        customerRepo.findById(clientId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found"
                ));

        LocalDate observationStart = snapshotDate.minusDays(180);

        // Observation window:
        // snapshotDate - 180 days < transactionDate <= snapshotDate
        List<CustomerTransaction> transactions =
                transactionRepo
                        .findByClientIdAndTransactionDateBetweenOrderByTransactionDateAsc(
                                clientId,
                                observationStart.plusDays(1),
                                snapshotDate
                        );

        if (transactions.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "No transactions found in the 180-day observation window. " +
                            "Check the snapshot date and customer's transaction history."
            );
        }

        CustomerTransaction latestTransaction =
                transactions.get(transactions.size() - 1);

        // 1. Days since last transaction
        long daysSinceLastTransaction =
                ChronoUnit.DAYS.between(
                        latestTransaction.getTransactionDate(),
                        snapshotDate
                );

        // 2. Transactions in the last 30 days
        long transactions30d = transactions.stream()
                .filter(t -> t.getTransactionDate()
                        .isAfter(snapshotDate.minusDays(30)))
                .count();

        // 3. Transactions in the last 90 days
        long transactions90d = transactions.stream()
                .filter(t -> t.getTransactionDate()
                        .isAfter(snapshotDate.minusDays(90)))
                .count();

        // Previous 30-day period: days 31–60 before snapshot
        long previous30d = transactions.stream()
                .filter(t -> t.getTransactionDate()
                        .isAfter(snapshotDate.minusDays(60)))
                .filter(t -> !t.getTransactionDate()
                        .isAfter(snapshotDate.minusDays(30)))
                .count();

        // 4. Transactions in the last 180 days
        long transactions180d = transactions.size();

        // 5. Number of active months
        Set<YearMonth> activeMonths = transactions.stream()
                .map(t -> YearMonth.from(t.getTransactionDate()))
                .collect(Collectors.toSet());

        // 6. Average transaction amount
        double averageAmount = transactions.stream()
                .mapToDouble(t -> decimalValue(t.getAmount()))
                .average()
                .orElse(0.0);

        // 7. Total transaction amount
        double totalAmount = transactions.stream()
                .mapToDouble(t -> decimalValue(t.getAmount()))
                .sum();

        // 8. Population standard deviation of transaction amounts
        double amountStd = calculatePopulationStd(transactions);

        // 9. Average balance
        double averageBalance = transactions.stream()
                .mapToDouble(t -> decimalValue(t.getBalance()))
                .average()
                .orElse(0.0);

        // 10. Latest balance
        double latestBalance =
                decimalValue(latestTransaction.getBalance());

        // 11. Recent activity change
        double recentActivityChange =
                (double) (transactions30d - previous30d)
                        / Math.max(previous30d, 1);

        return new CustomerFeaturesRequest(
                clientId,
                (double) daysSinceLastTransaction,
                (double) transactions30d,
                (double) transactions90d,
                (double) transactions180d,
                (double) activeMonths.size(),
                averageAmount,
                totalAmount,
                amountStd,
                averageBalance,
                latestBalance,
                recentActivityChange
        );
    }

    private double calculatePopulationStd(
            List<CustomerTransaction> transactions
    ) {

        double mean = transactions.stream()
                .mapToDouble(t -> decimalValue(t.getAmount()))
                .average()
                .orElse(0.0);

        double variance = transactions.stream()
                .mapToDouble(t -> {
                    double difference =
                            decimalValue(t.getAmount()) - mean;

                    return difference * difference;
                })
                .average()
                .orElse(0.0);

        return Math.sqrt(variance);
    }

    private double decimalValue(BigDecimal value) {
        return value == null ? 0.0 : value.doubleValue();
    }
}
