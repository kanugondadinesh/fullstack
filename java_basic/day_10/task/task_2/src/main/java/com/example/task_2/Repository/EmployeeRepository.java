package com.example.task_2.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task_2.Model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer>{
    List<Employee> findByDepartment(String department);
    
}