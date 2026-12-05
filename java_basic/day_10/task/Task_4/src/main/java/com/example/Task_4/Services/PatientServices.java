package com.example.Task_4.Services;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Task_4.DAO.PatientDAO;
import com.example.Task_4.Model.Patient;

@Service
public class PatientServices {
    public final PatientDAO dao;

    PatientServices(PatientDAO dao) {
        this.dao = dao;
    }

    public Patient savePat(Patient patient) {
        return dao.savePatient(patient);
    }

    public List<Patient> getAllPat() {
        return dao.getAllPatients();
    }

    public Patient getPatById(int id) {
        return dao.GetPatientById(id);
    }

    public Patient updatePati(int id, Patient patient) {
        return dao.updatePatient(id, patient);
    }

    public void deletePatById(int id) {
        dao.deletePatientById(id);
    }

    public List<Patient> GetPatientByDoc(String doctorName) {
        return dao.GetPatientByDoctor(doctorName);
    }

    public List<Patient> GetPatientByDis(String disease) {
        return dao.GetPatientByDisease(disease);
    }

    public List<Patient> GetPatientByStat(String status) {
        return dao.GetPatientByStatus(status);
    }

    public List<Patient> GetPatientByAgeAbove(int age) {
        return dao.GetPatientByAgeAbove(age);
    }
}