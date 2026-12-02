
package com.security.demo.Dto.Request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.time.LocalDate;
import java.util.List;

public record CustomerRequest(

        @Size(max = 100)
        String displayName,

        @NotNull
        @Pattern(
                regexp = "[MF]",
                message = "Gender must be M or F"
        )
        String gender,

        @NotNull
        @Past
        LocalDate birthDate,

        @NotNull
        @Positive
        Integer districtId,

        Integer accountId,

        LocalDate accountCreated,

        String statementFreq,

        @Valid
        List<CustomerTransactionRequest> transactions

) {
}
