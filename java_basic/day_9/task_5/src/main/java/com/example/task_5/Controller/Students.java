package com.example.task_5.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

 
@RestController 
@RequestMapping("/product")
public class Students {
@GetMapping ("/{name}")
public String Pdname(@PathVariable("name")  String name){
    return "name : "+name;
}

    
}
