package com.HospitalManagement.org.module3.service;

import com.HospitalManagement.org.module3.entity.AppointmentEntity;
import com.HospitalManagement.org.module3.repository.AppointmentRepository;
import com.HospitalManagement.org.module3.repository.DoctorRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    @Transactional
    public void deleteDoctorById(Long doctorId)
    {
        doctorRepository.findById(doctorId).orElseThrow();
        doctorRepository.deleteById(doctorId);
    }

}
