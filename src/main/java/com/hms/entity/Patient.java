package com.hms.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@Table(name = "patients")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 120)
    private String name;

    @NotNull @Min(1) @Max(120)
    private Integer age;

    @NotBlank @Size(max = 20)
    private String phone;

    @Email @Size(max = 150)
    private String email;

    public Patient() {}
    public Patient(String name, Integer age, String phone, String email) {
        this.name = name; this.age = age; this.phone = phone; this.email = email;
    }
    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getAge() { return age; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setAge(Integer age) { this.age = age; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setEmail(String email) { this.email = email; }
}
