package com.example.task_3.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/students")
public class StudentController {
    @GetMapping     
    public String Studetails(){
        return "Dinesh \n cseai \nmti";
    }
    @GetMapping ("/name")
    public String name(){
        return "dinrsh";
    }

    @GetMapping ("/dept")
    public  String class1(){
        return "cse ai";
    }
}
