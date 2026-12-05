package com.hms.controller;

import com.hms.repository.*;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {
    private final PatientRepository patients;
    private final DoctorRepository doctors;
    private final AppointmentRepository appointments;
    private final BillRepository bills;

    public DashboardController(PatientRepository patients, DoctorRepository doctors,
                               AppointmentRepository appointments, BillRepository bills) {
        this.patients = patients; this.doctors = doctors;
        this.appointments = appointments; this.bills = bills;
    }

    @GetMapping
    public Map<String, Long> summary() {
        return Map.of(
                "patients", patients.count(),
                "doctors", doctors.count(),
                "appointments", appointments.count(),
                "bills", bills.count()
        );
    }
}
