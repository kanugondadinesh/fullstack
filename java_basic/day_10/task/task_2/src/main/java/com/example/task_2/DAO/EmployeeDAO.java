package com.example.task_2.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.task_2.Model.Employee;
import com.example.task_2.Repository.EmployeeRepository;

@Component 
public class EmployeeDAO {
    private final EmployeeRepository repository;
    EmployeeDAO(EmployeeRepository Repository, EmployeeRepository repository){
        this.repository=repository;
    }
    public Employee saveEmployee(Employee employee){
        return repository.save(employee);
    }
    public List<Employee> getAddEmployees(){
        return repository.findAll();
        
    }
    
    

    
}
