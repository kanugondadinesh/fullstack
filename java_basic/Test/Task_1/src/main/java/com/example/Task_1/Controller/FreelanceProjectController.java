package com.example.Task_1.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Task_1.Model.FreelanceProject;
import com.example.Task_1.Service.FreelanceProjectServices;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/freelance-projects")
public class FreelanceProjectController {
    public final FreelanceProjectServices services;

    FreelanceProjectController(FreelanceProjectServices services) {
        this.services = services;
    }

    @PostMapping
    public FreelanceProject addProject(@RequestBody FreelanceProject project) {
        return services.saveProj(project);
    }

    @GetMapping
    public List<FreelanceProject> getALL() {
        return services.getAllProj();
    }

    @GetMapping("/{id}")
    public FreelanceProject getProjById(@PathVariable("id") Long id) {
        return services.getProjById(id);
    }

    @PutMapping("/{id}")
    public FreelanceProject updateProj(@PathVariable("id") Long id, @RequestBody FreelanceProject project) {
        return services.updateProje(id, project);
    }

    @DeleteMapping("/{id}")
    public void delProjById(@PathVariable("id") Long id) {
        services.deleteProjById(id);
    }
}