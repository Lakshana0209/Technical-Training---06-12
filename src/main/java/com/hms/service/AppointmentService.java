package com.hms.service;

import com.hms.dto.AppointmentRequest;
import com.hms.entity.*;
import com.hms.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentService(AppointmentRepository appointmentRepository,
                              PatientRepository patientRepository,
                              DoctorRepository doctorRepository) {
        this.appointmentRepository = appointmentRepository;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @Transactional
    public Appointment book(AppointmentRequest request) {
        Patient patient = patientRepository.findById(request.patientId())
                .orElseThrow(() -> new IllegalArgumentException("Patient not found: " + request.patientId()));
        Doctor doctor = doctorRepository.findById(request.doctorId())
                .orElseThrow(() -> new IllegalArgumentException("Doctor not found: " + request.doctorId()));
        if (request.appointmentDateTime() == null || !request.appointmentDateTime().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Appointment must be in the future");
        }
        if (appointmentRepository.existsByDoctorIdAndAppointmentDateTimeAndStatus(
                doctor.getId(), request.appointmentDateTime(), AppointmentStatus.BOOKED)) {
            throw new IllegalStateException("This doctor already has an appointment at that time");
        }
        return appointmentRepository.save(new Appointment(patient, doctor, request.appointmentDateTime(), request.reason()));
    }

    public List<Appointment> findAll() { return appointmentRepository.findAll(); }

    @Transactional
    public void cancel(Long id) {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Appointment not found: " + id));
        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new IllegalStateException("Appointment is already cancelled");
        }
        appointment.setStatus(AppointmentStatus.CANCELLED);
    }
}
