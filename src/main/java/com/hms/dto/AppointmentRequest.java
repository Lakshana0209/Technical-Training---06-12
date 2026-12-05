package com.hms.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public record AppointmentRequest(
        @NotNull @Positive Long patientId,
        @NotNull @Positive Long doctorId,
        @NotNull LocalDateTime appointmentDateTime,
        @Size(max = 500) String reason
) {}
