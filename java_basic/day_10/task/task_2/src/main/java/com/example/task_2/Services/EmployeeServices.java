package com.example.task_2.Services;

import java.util.List;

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
    public List<Employee> getAllEmp(){
        return  dao.getAddEmployees();
        
    }
    public Employee getEmpById(int id ){
        return dao.GetEmployeeById(id);
    }
    public Employee updateEmplo(int id ,Employee employee){
        return dao.updateEmployee(id,employee);
    }
    public void deleteEmpById(int id){
        dao.deleteEmployeeById(id);
    }
    public List <Employee> GetEmployeeByDet(String dept){
        return dao.GetEmployeeByDepartment(dept);
    }
}
