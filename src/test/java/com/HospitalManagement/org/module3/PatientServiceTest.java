package com.HospitalManagement.org.module3;

import com.HospitalManagement.org.module3.dto.BloodGroupStats;
import com.HospitalManagement.org.module3.dto.PatientInfo;
import com.HospitalManagement.org.module3.dto.PatientInfoC;
import com.HospitalManagement.org.module3.repository.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testPatient()
    {
////        List<PatientEntity> patientList = patientRepository.findAll();
//        List<BloodGroupStats> patientList = patientRepository.getBloodGroupStats();
//        for(BloodGroupStats p : patientList)
//        {
//            System.out.println(p);
//        }
        int rowsAffected = patientRepository.updatePatientNameWithId("Anuj Sharma", 1L);
        System.out.println(rowsAffected);
   }


}
