package com.security.demo.Dto.Response;


import java.math.BigDecimal;
import java.time.LocalDate;

public record CustomerTransactionResponse(

        Long transactionId,

        Integer clientId,

        LocalDate transactionDate,

        String transactionType,

        String operation,

        BigDecimal amount,

        BigDecimal balance,

        String kSymbol,

        String bank,

        String counterpartyAccount

) {
}

