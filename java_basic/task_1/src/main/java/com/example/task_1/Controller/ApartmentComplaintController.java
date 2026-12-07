// ApartmentComplaintController.java
package com.example.task_1.Controller;

import java.util.List;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import com.example.task_1.Model.ApartmentComplaint;
import com.example.task_1.Services.ApartmentComplaintServices;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/apartment-complaints")
public class ApartmentComplaintController {
    public final ApartmentComplaintServices services;

    ApartmentComplaintController(ApartmentComplaintServices services) {
        this.services = services;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApartmentComplaint addComplaint(@RequestBody ApartmentComplaint complaint) {
        return services.saveComp(complaint);
    }

    @GetMapping
    public List<ApartmentComplaint> getALL() {
        return services.getAllComp();
    }

    @GetMapping("/{id}")
    public ApartmentComplaint getCompById(@PathVariable("id") Long id) {
        return services.getCompById(id);
    }

    @PutMapping("/{id}")
    public ApartmentComplaint updateComp(@PathVariable("id") Long id, @RequestBody ApartmentComplaint complaint) {
        return services.updateCompl(id, complaint);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delCompById(@PathVariable("id") Long id) {
        services.deleteCompById(id);
    }
}