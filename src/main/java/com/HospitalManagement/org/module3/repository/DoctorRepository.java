package com.HospitalManagement.org.module3.repository;

import com.HospitalManagement.org.module3.entity.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<DoctorEntity, Long> {
}