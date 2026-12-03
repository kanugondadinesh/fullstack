package com.example.Task_1.DAO;

import java.util.List;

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
    public List <Stud> getAllStudents(){
        return repository.findAll();
    }

    public Stud getStudById(int id){
        return repository.findById(id).get();
    }
    public Stud updateStudents(int id,Stud student)
    {
        Stud oldRecord=repository.findById(id).orElseThrow();
        oldRecord.setStudentName(student.getStudentName());
        oldRecord.setEmail(student.getEmail());
        oldRecord.setPhoneNumber(student.getPhoneNumber());
        oldRecord.setDepartment(student.getDepartment());
        oldRecord.setYear(student.getYear());
        oldRecord.setAdmissionDate(student.getAdmissionDate());
        oldRecord.setFeeStatus(student.getFeeStatus());
        return repository.save(oldRecord);
    }
    public void deleteStudentById(int id){
        repository.deleteById(id);
    }
    
}
