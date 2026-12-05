package com.hms.service;

import com.hms.dto.DoctorRequest;
import com.hms.entity.Doctor;
import com.hms.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class DoctorService {
    private final DoctorRepository repository;
    public DoctorService(DoctorRepository repository) { this.repository = repository; }

    public Doctor create(DoctorRequest request) {
        return repository.save(new Doctor(request.name(), request.specialization(), request.phone(), request.email()));
    }
    public List<Doctor> findAll() { return repository.findAll(); }
}
