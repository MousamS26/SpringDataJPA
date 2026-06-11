package com.HospitalManagement.org.module3.repository;

import com.HospitalManagement.org.module3.entity.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
}