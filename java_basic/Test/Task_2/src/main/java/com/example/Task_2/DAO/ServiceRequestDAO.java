package com.example.Task_2.DAO;

import java.util.List;
import org.springframework.stereotype.Component;
import com.example.Task_2.Model.ServiceRequest;
import com.example.Task_2.Repository.ServiceRequestRepository;

@Component
public class ServiceRequestDAO {
    private final ServiceRequestRepository repository;

    ServiceRequestDAO(ServiceRequestRepository repository) {
        this.repository = repository;
    }

    public ServiceRequest saveRequest(ServiceRequest request) {
        return repository.save(request);
    }

    public List<ServiceRequest> getAllRequests() {
        return repository.findAll();
    }

    public ServiceRequest GetRequestById(Long id) {
        return repository.findById(id).get();
    }

    public ServiceRequest updateRequest(Long id, ServiceRequest request) {
        ServiceRequest oldData = repository.findById(id).orElseThrow();
        oldData.setCustomerName(request.getCustomerName());
        oldData.setMobileBrand(request.getMobileBrand());
        oldData.setMobileModel(request.getMobileModel());
        oldData.setIssueDescription(request.getIssueDescription());
        oldData.setServiceStatus(request.getServiceStatus());
        oldData.setEstimatedCost(request.getEstimatedCost());
        oldData.setReceivedDate(request.getReceivedDate());
        return repository.save(oldData);
    }

    public void deleteRequestById(Long id) {
        repository.deleteById(id);
    }
}