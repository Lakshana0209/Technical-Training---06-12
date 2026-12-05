package com.hms.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bills")
public class Bill {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id")
    private Patient patient;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal amount;

    @Column(length = 255)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BillStatus status = BillStatus.UNPAID;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Bill() {}
    public Bill(Patient patient, BigDecimal amount, String description) {
        this.patient = patient; this.amount = amount; this.description = description;
        this.status = BillStatus.UNPAID; this.createdAt = LocalDateTime.now();
    }
    public Long getId() { return id; }
    public Patient getPatient() { return patient; }
    public BigDecimal getAmount() { return amount; }
    public String getDescription() { return description; }
    public BillStatus getStatus() { return status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
