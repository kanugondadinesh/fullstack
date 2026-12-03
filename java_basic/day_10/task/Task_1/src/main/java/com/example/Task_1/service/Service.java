package com.example.Task_1.service;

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
}
