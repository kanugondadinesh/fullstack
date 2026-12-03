package com.example.task_2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.task_2.Model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee,Integer>{

    
}