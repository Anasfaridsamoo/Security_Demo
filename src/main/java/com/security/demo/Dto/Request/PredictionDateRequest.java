
package com.security.demo.Dto.Request;

import java.time.LocalDate;

public record PredictionDateRequest(
        LocalDate snapshotDate
) {
}
