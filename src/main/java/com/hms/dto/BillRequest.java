package com.hms.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record BillRequest(
        @NotNull @Positive Long patientId,
        @NotNull @DecimalMin(value = "0.01") BigDecimal amount,
        @Size(max = 255) String description
) {}
