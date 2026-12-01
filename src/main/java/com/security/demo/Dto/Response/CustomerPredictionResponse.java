
package com.security.demo.Dto.Response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CustomerPredictionResponse {

    private Integer client_id;

    private Double inactivity_probability;

    private String risk_category;

    private Boolean predicted_inactivity;
}
