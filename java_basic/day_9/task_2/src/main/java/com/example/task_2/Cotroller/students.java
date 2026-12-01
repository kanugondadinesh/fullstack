package com.example.task_2.Cotroller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
@RequestMapping ("/college")
public class students {
    @GetMapping
    public String collere(){
        return "mother theresa institution";
    }

    @GetMapping ("/dept")
    public String department(){
        return "Artificial_intelligence";

    }
    @GetMapping ("/course")
    public String course(){
        return "fullstack ";

    }
}
