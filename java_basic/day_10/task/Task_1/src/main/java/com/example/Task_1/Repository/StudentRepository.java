package com.example.Task_1.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Task_1.model.Stud;

public interface StudentRepository extends JpaRepository<Stud,Integer>{
    
}
