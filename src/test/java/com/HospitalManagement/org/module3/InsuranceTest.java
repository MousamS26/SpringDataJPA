package com.HospitalManagement.org.module3;
import com.HospitalManagement.org.module3.entity.AppointmentEntity;
import com.HospitalManagement.org.module3.entity.InsuranceEntity;
import com.HospitalManagement.org.module3.entity.PatientEntity;
import com.HospitalManagement.org.module3.repository.PatientRepository;
import com.HospitalManagement.org.module3.service.AppointmentService;
import com.HospitalManagement.org.module3.service.DoctorService;
import com.HospitalManagement.org.module3.service.InsuranceService;
import com.HospitalManagement.org.module3.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@SpringBootTest
@RequiredArgsConstructor
public class InsuranceTest {

    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private PatientService patientService; // Need to use AutoWired with each service
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private DoctorService doctorService;
    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void testAssignInsuranceToPatient()
    {
        InsuranceEntity insurance = InsuranceEntity.builder()
                .provider("HDFC Ergo")
                .policyNumber("HDFC_223311")
                .validUntil(LocalDate.of(2030, 1, 1))
                .build();

        var updatedInsurance = insuranceService.assignInsuranceToPatient(insurance, 1L);

        System.out.println(updatedInsurance);

        //patientService.deletePatientById(1L);

        var patient = insuranceService.removeInsuranceOfAPatient(1L);
        System.out.println(patient);
    }
    public void patientsWithAppointments()
    {
        List<PatientEntity> patients = patientRepository.getAllPatientsWithAppointments();

        for(var p: patients)
            System.out.println(p);
    }

    @Test
    public void testCreateNewAppointment()
    {
        AppointmentEntity appointmentEntity = AppointmentEntity.builder()
                .appointmentTime(LocalDateTime.of(2026, 06, 01, 14, 05, 00))
                .reason("Cancer")
                .build();

        var updatedAppointment = appointmentService.createNewAppointment(appointmentEntity, 1L, 2L);

        System.out.println(updatedAppointment);

        //patientService.deletePatientById(1L);
        doctorService.deleteDoctorById(2L);

    }


}
