package com.example.Task_1.DAO;

import org.springframework.stereotype.Component;

import com.example.Task_1.Repository.StudentRepository;
import com.example.Task_1.model.Stud;

@Component 
public class StudentDAO {
    private  StudentRepository  repository;
    StudentDAO(StudentRepository repository){
        this.repository=repository;
    }
    public Stud savaStudent(Stud student){
        return  repository.save(student);
    }

    
}
