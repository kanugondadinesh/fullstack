package com.example.demo3.Controller;

import java.security.Provider.Service;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo3.Service.StudentService;
import com.example.demo3.model.StudentEntity;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin (origins = "*")
@RestController
public class StudentController {

    public final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;

    }

    @GetMapping
    public String neme() {
        return "dinesh";

    }

    @PostMapping
    public StudentEntity addStudent(@RequestBody StudentEntity student) {
        return service.addStudent(student);

    }

    @GetMapping("/home")
    public List<StudentEntity> getStud() {
        return service.getAllStud();
    }

    @GetMapping("/get/{id}")
    public StudentEntity getbyid(@PathVariable("id") int id) {
        return service.getStudById(id);
    }


    @DeleteMapping("/del/{id}")
    public String deletestud(@PathVariable("id") int id) {
        try {
            service.deleteById(id);
            return "deleted sucess fully";
        } catch (Exception e) {
            return "not done";
        }
    }
    @PutMapping("/path/{id}")
    public StudentEntity putMethodName(@PathVariable("id") int id, @RequestBody StudentEntity entity) {
        
        
        return service.updaStud(id, entity);
    }

}
