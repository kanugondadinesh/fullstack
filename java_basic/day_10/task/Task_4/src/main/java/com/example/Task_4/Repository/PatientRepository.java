package com.example.Task_4.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task_4.Model.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer> {
    List<Patient> findByDoctorName(String doctorName);

    List<Patient> findByDisease(String disease);

    List<Patient> findByPatientStatus(String patientStatus);

    List<Patient> findByAgeGreaterThan(int age);
}