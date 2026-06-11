package com.HospitalManagement.org.module3.repository;

import com.HospitalManagement.org.module3.entity.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
}