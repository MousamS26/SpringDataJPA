package com.HospitalManagement.org.module3.repository;

import com.HospitalManagement.org.module3.dto.BloodGroupStats;
import com.HospitalManagement.org.module3.dto.PatientInfo;
import com.HospitalManagement.org.module3.dto.PatientInfoC;
import com.HospitalManagement.org.module3.entity.PatientEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PatientRepository  extends JpaRepository<PatientEntity, Long> {

    //Need to use aliases here as Spring Data uses 0,1,2 and tuples internally to map data. Having aliases helps it map the correct columns.
    @Query("select p.id as id, p.name as name, p.email as email from PatientEntity p")
    List<PatientInfo> getAllPatientsInfo();

    //New keyword is needed as we are creating new object
    @Query("select new com.HospitalManagement.org.module3.dto.PatientInfoC(p.id, p.name) " + "from PatientEntity p")
    List<PatientInfoC> getAllPatientInfoC();

    @Query("select new com.HospitalManagement.org.module3.dto.BloodGroupStats (p.bloodGroup, COUNT(p)) from PatientEntity p GROUP BY p.bloodGroup ORDER BY COUNT(p) DESC")
    List<BloodGroupStats> getBloodGroupStats();

    //Start transactional operation in Database internally
    @Modifying
    @Transactional
    @Query("UPDATE PatientEntity p set p.name = :name WHERE p.id = :id")
    int updatePatientNameWithId(@Param("name") String name, @Param("id")Long id );

    @Query("select p from PatientEntity p LEFT JOIN FETCH p.appointments")
    List<PatientEntity> getAllPatientsWithAppointments();

}
