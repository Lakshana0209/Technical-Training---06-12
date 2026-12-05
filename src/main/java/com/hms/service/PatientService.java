package com.hms.service;

import com.hms.dto.PatientRequest;
import com.hms.entity.Patient;
import com.hms.repository.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientService {
    private final PatientRepository repository;
    public PatientService(PatientRepository repository) { this.repository = repository; }

    public Patient create(PatientRequest request) {
        return repository.save(new Patient(request.name(), request.age(), request.phone(), request.email()));
    }
    public List<Patient> findAll() { return repository.findAll(); }
    public Patient findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new IllegalArgumentException("Patient not found: " + id));
    }
}
