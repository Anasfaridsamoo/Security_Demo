
package com.security.demo.Dto.Response;

import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@Data
@NoArgsConstructor
public class CustomerResponse {

    private Integer clientId;
    private String displayName;
    private String gender;
    private LocalDate birthDate;
    private Integer districtId;
    private Integer accountId;
    private LocalDate accountCreated;
    private String statementFreq;

    private BigDecimal inactivityProbability;
    private String riskCategory;
    private Boolean predictedInactivity;
    private LocalDateTime lastPredictionAt;
    

    // Getters and setters

}
