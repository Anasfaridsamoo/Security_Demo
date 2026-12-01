package com.security.demo.Dto.Request;


import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CustomerTransactionRequest(

        @NotNull(message = "Transaction date is required")
        LocalDate transactionDate,

        @NotBlank(message = "Transaction type is required")
        @Size(max = 30)
        String transactionType,

        @Size(max = 100)
        String operation,

        @NotNull(message = "Transaction amount is required")
        @DecimalMin(value = "0.0", message = "Amount cannot be negative")
        BigDecimal amount,

        @NotNull(message = "Balance is required")
        @DecimalMin(value = "0.0", message = "Balance cannot be negative")
        BigDecimal balance,

        @Size(max = 100)
        String kSymbol,

        @Size(max = 100)
        String bank,

        @Size(max = 50)
        String counterpartyAccount

) {
}

