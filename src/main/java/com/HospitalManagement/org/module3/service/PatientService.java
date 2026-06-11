package com.HospitalManagement.org.module3.service;

import com.HospitalManagement.org.module3.entity.PatientEntity;
import com.HospitalManagement.org.module3.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {

    private final PatientRepository patientRepository;

    @Transactional
    public void deletePatientById(Long patientId)
    {
        patientRepository.findById(patientId).orElseThrow();

        patientRepository.deleteById(patientId);
    }
}
