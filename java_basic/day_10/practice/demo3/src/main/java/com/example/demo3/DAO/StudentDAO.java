package com.example.demo3.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.demo3.Repository.StudentRepository;
import com.example.demo3.model.StudentEntity;

@Component 
public class StudentDAO {
    private final StudentRepository repository;
    public StudentDAO(StudentRepository repository){
        this.repository=repository;

    }
    public StudentEntity saveStudent(StudentEntity Student){
        return  repository.save(Student);
    }
    public  List<StudentEntity>getAllStudents(){
        return repository.findAll();

    }
    public StudentEntity getStudentById(int id){
        return repository.findById(id).get();
    }
    public void deleteStudent(int id){
        repository.deleteById(id);
    }
    public  StudentEntity updateStudent(int id,StudentEntity student){
        StudentEntity oldData=repository.findById(id).orElseThrow();
        oldData.setName(student.getName());
        oldData.setDept(student.getDept());
        oldData.setAge(student.getAge());
        return repository.save(oldData);
    }
}
