package com.example.Task_1.service;

import java.util.List;

import com.example.Task_1.DAO.StudentDAO;
import com.example.Task_1.model.Stud;

@org.springframework.stereotype.Service
public class Service {
    private final StudentDAO dao;

    public Service(StudentDAO dao) {
        this.dao = dao;
    }

    public Stud addStud(Stud student) {
        return dao.savaStudent(student);
    }
    public List getAllStud(){
        return dao.getAllStudents();
    }
    public Stud getById(int id){
        return dao.getStudById(id);
    }
    public Stud updateStud(int id ,Stud student){
        return dao.updateStudents(id, student);

    }
    public void deleteStudById(int id){
        dao.deleteStudentById(id);
    }
}
