package com.security.demo.Dto.Request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomerFeaturesRequest {

    private Integer client_id;
    private Double days_since_last_transaction;
    private Double transactions_30d;
    private Double transactions_90d;
    private Double transactions_180d;
    private Double active_months_180d;
    private Double average_amount;
    private Double total_amount;
    private Double amount_std;
    private Double average_balance;
    private Double latest_balance;
    private Double recent_activity_change;
}

