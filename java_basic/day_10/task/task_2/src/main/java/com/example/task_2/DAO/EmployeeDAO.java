package com.example.task_2.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.example.task_2.Model.Employee;
import com.example.task_2.Repository.EmployeeRepository;

@Component
public class EmployeeDAO {
    private final EmployeeRepository repository;

    EmployeeDAO(EmployeeRepository Repository, EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee saveEmployee(Employee employee) {
        return repository.save(employee);
    }

    public List<Employee> getAddEmployees() {
        return repository.findAll();
    }

    public Employee GetEmployeeById(int id) {
        return repository.findById(id).get();
    }
    public Employee updateEmployee(int id, Employee employee) {
    Employee oldData = repository.findById(id).orElseThrow();
    
    oldData.setEmployeeName(employee.getEmployeeName());
    oldData.setEmail(employee.getEmail());
    oldData.setPhoneNumber(employee.getPhoneNumber());
    oldData.setDesignation(employee.getDesignation());
    oldData.setDepartment(employee.getDepartment());
    oldData.setSalary(employee.getSalary());
    oldData.setJoiningDate(employee.getJoiningDate());
    oldData.setEmploymentStatus(employee.getEmploymentStatus());
    
    return repository.save(oldData);
}
    public void deleteEmployeeById(int id){
        repository.deleteById(id);
    }
    public List<Employee> GetEmployeeByDepartment(String dept) {
        return repository.findByDepartment(dept);
    }
}
