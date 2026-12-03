package com.example.task_2.Services;

import org.springframework.stereotype.Service;

import com.example.task_2.DAO.EmployeeDAO;
import com.example.task_2.Model.Employee;
@Service 
public class EmployeeServices {
    public final EmployeeDAO dao;
    EmployeeServices (EmployeeDAO dao){
        this.dao=dao;

    }
    public Employee saveEmp(Employee employee){
        return dao.saveEmployee(employee);
    }
    public Employee getAllEmp(){
        return(Employee) dao.getAddEmployees();
        
    }
}
