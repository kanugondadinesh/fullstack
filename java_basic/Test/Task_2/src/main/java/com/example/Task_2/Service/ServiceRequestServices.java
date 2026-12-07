package com.example.Task_2.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Task_2.DAO.ServiceRequestDAO;
import com.example.Task_2.Model.ServiceRequest;

@Service
public class ServiceRequestServices {
    public final ServiceRequestDAO dao;

    ServiceRequestServices(ServiceRequestDAO dao) {
        this.dao = dao;
    }

    public ServiceRequest saveReq(ServiceRequest request) {
        return dao.saveRequest(request);
    }

    public List<ServiceRequest> getAllReq() {
        return dao.getAllRequests();
    }

    public ServiceRequest getReqById(Long id) {
        return dao.GetRequestById(id);
    }

    public ServiceRequest updateRequ(Long id, ServiceRequest request) {
        return dao.updateRequest(id, request);
    }

    public void deleteReqById(Long id) {
        dao.deleteRequestById(id);
    }
}