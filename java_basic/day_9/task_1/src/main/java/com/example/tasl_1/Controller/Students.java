package com.example.tasl_1.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController 
public class Students {
    
     @GetMapping ("/welcome")
    public String tel(){
        return "Welcome to Spring Boot Development";
       

    }
    @GetMapping ("/about")
    public String display(){
        return "dinesh \n cse ai \n mti";
    }
}
