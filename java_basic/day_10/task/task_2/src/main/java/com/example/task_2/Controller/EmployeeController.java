package com.example.task_2.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.example.task_2.Model.Employee;
import com.example.task_2.Services.EmployeeServices;

import java.util.List;

import javax.swing.event.ListDataEvent;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin (origins ="*")
@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
    public final EmployeeServices services;

    EmployeeController(EmployeeServices services) {
        this.services = services;
    }

    @PostMapping
    public Employee addEmp(@RequestBody Employee employee) {
        return services.saveEmp(employee);
    }

    @GetMapping
    public List<Employee> getALL() {
        return services.getAllEmp();
    }

    @GetMapping("/{id}")
    public Employee getEmpById(@PathVariable("id") int id) {
        return services.getEmpById(id);
    }

    @PutMapping("/{id}")
    public Employee updateEmp(@PathVariable("id") int id, @RequestBody Employee employee) {
        return services.updateEmplo(id, employee);
    }

    @DeleteMapping("/{id}")
    public void delEmpById(@PathVariable("id") int id) {
        services.deleteEmpById(id);
    }

    @GetMapping("/dept/{dept}")
    public List<Employee> GetByDept(@PathVariable("dept") String dept) {
        return services.GetEmployeeByDet(dept);
    }

}
