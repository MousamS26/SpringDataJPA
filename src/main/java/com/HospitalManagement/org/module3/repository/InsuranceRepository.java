package com.HospitalManagement.org.module3.repository;

import com.HospitalManagement.org.module3.entity.InsuranceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<InsuranceEntity, Long> {
}