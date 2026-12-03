package com.example.Task_1.Controller;


import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Task_1.model.Stud;
import com.example.Task_1.service.Service;
import org.springframework.web.bind.annotation.PutMapping;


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
    @GetMapping
    public List <Stud> getStud(){
        return service.getAllStud();
    }
    @GetMapping ("/{id}")
    public Stud getid(@PathVariable ("id") int id){
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Stud updtstud(@PathVariable("id") int id, @RequestBody Stud student) {
        
        return service.updateStud(id, student);
    }
    @DeleteMapping ("/{id}")
    public void deleteById(@PathVariable("id") int id){
        service.deleteStudById(id);

    }

}

