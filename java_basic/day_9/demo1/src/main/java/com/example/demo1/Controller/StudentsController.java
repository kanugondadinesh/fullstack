package com.example.demo1.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.PutExchange;

@RestController 
@RequestMapping ("/student")
public class StudentsController{
    @PutMapping  ("/name")
    public String getMethodName() {
        return "dinesh";
    }
     @PostMapping ("/leapyear")
    public String getMethodName1() {
        return "abhilash leap year";
    }
    @DeleteMapping  ("/delete")
    public String getMethodName2() {
        return "abhilash leap year";
    }
    
}