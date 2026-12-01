package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

@RestController 
@RequestMapping("/api")
public class TeacherController{

    @PostMapping ("/students")
    public String newstu(){
        return "add a new students ";
    }
    @PutMapping ("/students")
    public String newl(){
        return "put method";
    }
}