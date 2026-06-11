package com.HospitalManagement.org.module3.service;

import com.HospitalManagement.org.module3.entity.InsuranceEntity;
import com.HospitalManagement.org.module3.entity.PatientEntity;
import com.HospitalManagement.org.module3.repository.InsuranceRepository;
import com.HospitalManagement.org.module3.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {

    private final InsuranceRepository insuranceRepository;

    private final PatientRepository patientRepository;

    @Transactional
    public InsuranceEntity assignInsuranceToPatient(InsuranceEntity insuranceEntity, Long patientId) // Insurance is currently in Transient state. As it does not exist within DB yet.
    {
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow();
        //Patient is the owning side. It will set the insurance in join column.
        patient.setInsurance(insuranceEntity); //Patient has been dirtied

        insuranceEntity.setPatient(patient); //Optional Bi-directional mapping.

        return insuranceEntity;
    }

    @Transactional
    public PatientEntity removeInsuranceOfAPatient(Long patientId) // Insurance is currently in Transient state. As it does not exist within DB yet.
    {
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow();
        //Patient is the owning side. It will set the insurance in join column.
        patient.setInsurance(null); //Patient has been dirtied
        return patient;
    }


}
