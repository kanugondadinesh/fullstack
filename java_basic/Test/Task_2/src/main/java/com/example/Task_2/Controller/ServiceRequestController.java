package com.example.Task_2.Controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Task_2.Model.ServiceRequest;
import com.example.Task_2.Service.ServiceRequestServices;

import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/service-requests")
public class ServiceRequestController {
    public final ServiceRequestServices services;

    ServiceRequestController(ServiceRequestServices services) {
        this.services = services;
    }

    @PostMapping
    public ServiceRequest addRequest(@RequestBody ServiceRequest request) {
        return services.saveReq(request);
    }

    @GetMapping
    public List<ServiceRequest> getALL() {
        return services.getAllReq();
    }

    @GetMapping("/{id}")
    public ServiceRequest getReqById(@PathVariable("id") Long id) {
        return services.getReqById(id);
    }

    @PutMapping("/{id}")
    public ServiceRequest updateReq(@PathVariable("id") Long id, @RequestBody ServiceRequest request) {
        return services.updateRequ(id, request);
    }

    @DeleteMapping("/{id}")
    public void delReqById(@PathVariable("id") Long id) {
        services.deleteReqById(id);
    }
}