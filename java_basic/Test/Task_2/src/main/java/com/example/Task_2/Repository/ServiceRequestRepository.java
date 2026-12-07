package com.example.Task_2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Task_2.Model.ServiceRequest;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
}