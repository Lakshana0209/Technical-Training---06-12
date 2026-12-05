package com.hms.service;

import com.hms.dto.BillRequest;
import com.hms.entity.Bill;
import com.hms.entity.Patient;
import com.hms.repository.BillRepository;
import com.hms.repository.PatientRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BillingService {
    private final BillRepository billRepository;
    private final PatientRepository patientRepository;
    public BillingService(BillRepository billRepository, PatientRepository patientRepository) {
        this.billRepository = billRepository; this.patientRepository = patientRepository;
    }
    public Bill create(BillRequest request) {
        Patient patient = patientRepository.findById(request.patientId())
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + request.patientId()));
        return billRepository.save(new Bill(patient, request.amount(), request.description()));
    }
    public List<Bill> findAll() { return billRepository.findAll(); }
}
