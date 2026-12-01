
package com.security.demo.Dto.Response;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class BatchPredictionResponse {

    private String model_name;

    private Integer total_customers;

    private List<CustomerPredictionResponse> predictions;
}
