package com.hms.controller;

import com.hms.dto.DoctorRequest;
import com.hms.entity.Doctor;
import com.hms.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {
    private final DoctorService service;
    public DoctorController(DoctorService service) { this.service = service; }
    @GetMapping public List<Doctor> all() { return service.findAll(); }
    @PostMapping public Doctor create(@Valid @RequestBody DoctorRequest request) { return service.create(request); }
}
