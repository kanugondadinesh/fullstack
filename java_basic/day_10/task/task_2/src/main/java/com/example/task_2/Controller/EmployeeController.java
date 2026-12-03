package com.example.task_2.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.task_2.Model.Employee;
import com.example.task_2.Services.EmployeeServices;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;



@RestController 
@RequestMapping ("/api/employee")
public class EmployeeController {
    public final EmployeeServices services ;
    EmployeeController(EmployeeServices services){
        this.services=services;
    }
    @PostMapping 
    public Employee addEmp(@RequestBody Employee employee) {
        return services.saveEmp(employee);
    }
    @GetMapping
    public Employee getALL() {
        return services.getAllEmp();
    }
    
    
    
    
}
