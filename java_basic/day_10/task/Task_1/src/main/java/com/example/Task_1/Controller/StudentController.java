package com.example.Task_1.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task_1.model.Stud;
import com.example.Task_1.service.Service;

@RestController
@RequestMapping("/api/student")
public class StudentController {
    private final Service service;

    public StudentController(Service service) {
        this.service = service;
    }

    @PostMapping
    public Stud addStudent(@RequestBody Stud student) {
        return service.addStud(student);
    }
}
