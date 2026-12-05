package com.example.Task_4.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Task_4.Model.Patient;
import com.example.Task_4.Services.PatientServices;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/patients")
public class PatientController {
    public final PatientServices services;

    PatientController(PatientServices services) {
        this.services = services;
    }

    @PostMapping
    public Patient addPatient(@RequestBody Patient patient) {
        return services.savePat(patient);
    }

    @GetMapping
    public List<Patient> getALL() {
        return services.getAllPat();
    }

    @GetMapping("/{id}")
    public Patient getPatById(@PathVariable("id") int id) {
        return services.getPatById(id);
    }

    @PutMapping("/{id}")
    public Patient updatePat(@PathVariable("id") int id, @RequestBody Patient patient) {
        return services.updatePati(id, patient);
    }

    @DeleteMapping("/{id}")
    public void delPatById(@PathVariable("id") int id) {
        services.deletePatById(id);
    }

    @GetMapping("/doctor/{doctorName}")
    public List<Patient> GetByDoctor(@PathVariable("doctorName") String doctorName) {
        return services.GetPatientByDoc(doctorName);
    }

    @GetMapping("/disease/{disease}")
    public List<Patient> GetByDisease(@PathVariable("disease") String disease) {
        return services.GetPatientByDis(disease);
    }

    @GetMapping("/status/{status}")
    public List<Patient> GetByStatus(@PathVariable("status") String status) {
        return services.GetPatientByStat(status);
    }

    @GetMapping("/age/above/{age}")
    public List<Patient> GetByAgeAbove(@PathVariable("age") int age) {
        return services.GetPatientByAgeAbove(age);
    }
}