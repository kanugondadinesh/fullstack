package com.example.task_4;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/students")
public class Student {
    @GetMapping ("/{id}")
    public String id(@PathVariable int id){
        return "id = "+id;  
    }
}
