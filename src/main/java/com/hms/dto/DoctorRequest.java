package com.hms.dto;

import jakarta.validation.constraints.*;

public record DoctorRequest(
        @NotBlank @Size(max = 120) String name,
        @NotBlank @Size(max = 120) String specialization,
        @Size(max = 20) String phone,
        @Email @Size(max = 150) String email
) {}
