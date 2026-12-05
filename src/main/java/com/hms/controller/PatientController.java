package com.hms.controller;

import com.hms.dto.PatientRequest;
import com.hms.entity.Patient;
import com.hms.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service) { this.service = service; }
    @GetMapping public List<Patient> all() { return service.findAll(); }
    @GetMapping("/{id}") public Patient byId(@PathVariable Long id) { return service.findById(id); }
    @PostMapping public Patient create(@Valid @RequestBody PatientRequest request) { return service.create(request); }
}
