package com.HospitalManagement.org.module3.entity;

import com.HospitalManagement.org.module3.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@ToString
@Table(name = "patient")
public class PatientEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private LocalDate birthDate;
    private String email;
    private String gender;
    @Enumerated(value = EnumType.STRING)
    private BloodGroupType bloodGroup;
    @CreationTimestamp
    private LocalDateTime createdAt;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY) //Stating Insurance is a child
    @JoinColumn(name = "patientInsurance", unique = true) //owning side
    private InsuranceEntity insurance;

    @ToString.Exclude
    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL) //inverse side
    private List<AppointmentEntity> appointments = new ArrayList<>();
}
