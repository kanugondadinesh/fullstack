package com.example.Task_4.DAO;

import java.util.List;
import org.springframework.stereotype.Component;
import com.example.Task_4.Model.Patient;
import com.example.Task_4.Repository.PatientRepository;

@Component
public class PatientDAO {
    private final PatientRepository repository;

    PatientDAO(PatientRepository repository) {
        this.repository = repository;
    }

    public Patient savePatient(Patient patient) {
        if (patient.getPatientName() == null || patient.getPatientName().trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name is mandatory");
        }
        if (patient.getAge() <= 0 || patient.getAge() > 150) {
            throw new IllegalArgumentException("Patient age must be valid");
        }
        if (patient.getPatientStatus() == null || patient.getPatientStatus().trim().isEmpty()) {
            patient.setPatientStatus("ADMITTED");
        }
        return repository.save(patient);
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    public Patient GetPatientById(int id) {
        return repository.findById(id).get();
    }

    public Patient updatePatient(int id, Patient patient) {
        if (patient.getPatientName() == null || patient.getPatientName().trim().isEmpty()) {
            throw new IllegalArgumentException("Patient name is mandatory");
        }
        if (patient.getAge() <= 0 || patient.getAge() > 150) {
            throw new IllegalArgumentException("Patient age must be valid");
        }
        Patient oldData = repository.findById(id).orElseThrow();
        oldData.setPatientName(patient.getPatientName());
        oldData.setAge(patient.getAge());
        oldData.setGender(patient.getGender());
        oldData.setPhoneNumber(patient.getPhoneNumber());
        oldData.setDisease(patient.getDisease());
        oldData.setDoctorName(patient.getDoctorName());
        oldData.setAdmissionDate(patient.getAdmissionDate());
        oldData.setRoomNumber(patient.getRoomNumber());
        oldData.setPatientStatus(patient.getPatientStatus());
        return repository.save(oldData);
    }

    public void deletePatientById(int id) {
        repository.deleteById(id);
    }

    public List<Patient> GetPatientByDoctor(String doctorName) {
        return repository.findByDoctorName(doctorName);
    }

    public List<Patient> GetPatientByDisease(String disease) {
        return repository.findByDisease(disease);
    }

    public List<Patient> GetPatientByStatus(String status) {
        return repository.findByPatientStatus(status);
    }

    public List<Patient> GetPatientByAgeAbove(int age) {
        return repository.findByAgeGreaterThan(age);
    }
}