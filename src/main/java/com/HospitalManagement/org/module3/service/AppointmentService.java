package com.HospitalManagement.org.module3.service;

import com.HospitalManagement.org.module3.entity.AppointmentEntity;
import com.HospitalManagement.org.module3.entity.DoctorEntity;
import com.HospitalManagement.org.module3.entity.PatientEntity;
import com.HospitalManagement.org.module3.repository.AppointmentRepository;
import com.HospitalManagement.org.module3.repository.DoctorRepository;
import com.HospitalManagement.org.module3.repository.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService
{
    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public AppointmentEntity createNewAppointment(AppointmentEntity appointmentEntity, Long patientId, Long doctorId)
    {
        PatientEntity patientEntity = patientRepository.findById(patientId).orElseThrow();
        DoctorEntity doctorEntity = doctorRepository.findById(doctorId).orElseThrow();


        appointmentEntity.setPatient(patientEntity); // Currently in Transient State
        appointmentEntity.setDoctor(doctorEntity);   // Currently in Transient State

        appointmentRepository.save(appointmentEntity);


        return appointmentEntity;
    }

}
