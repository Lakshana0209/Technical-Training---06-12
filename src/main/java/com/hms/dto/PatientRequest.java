package com.hms.dto;

import jakarta.validation.constraints.*;

public record PatientRequest(
        @NotBlank @Size(max = 120) String name,
        @NotNull @Min(1) @Max(120) Integer age,
        @NotBlank @Size(max = 20) String phone,
        @Email @Size(max = 150) String email
) {}
