// ApartmentComplaintDAO.java
package com.example.task_1.DAO;

import java.util.List;
import org.springframework.stereotype.Component;
import com.example.task_1.Model.ApartmentComplaint;
import com.example.task_1.Repository.ApartmentComplaintRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Component
public class ApartmentComplaintDAO {
    private final ApartmentComplaintRepository repository;

    ApartmentComplaintDAO(ApartmentComplaintRepository repository) {
        this.repository = repository;
    }

    public ApartmentComplaint saveComplaint(ApartmentComplaint complaint) {
        return repository.save(complaint);
    }

    public List<ApartmentComplaint> getAllComplaints() {
        return repository.findAll();
    }

    public ApartmentComplaint GetComplaintById(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Complaint not found with id: " + id
            ));
    }

    public ApartmentComplaint updateComplaint(Long id, ApartmentComplaint complaint) {
        ApartmentComplaint oldData = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Complaint not found with id: " + id
            ));
        oldData.setResidentName(complaint.getResidentName());
        oldData.setApartmentNumber(complaint.getApartmentNumber());
        oldData.setComplaintCategory(complaint.getComplaintCategory());
        oldData.setComplaintDescription(complaint.getComplaintDescription());
        oldData.setPriorityLevel(complaint.getPriorityLevel());
        oldData.setAssignedStaff(complaint.getAssignedStaff());
        oldData.setComplaintDate(complaint.getComplaintDate());
        oldData.setComplaintStatus(complaint.getComplaintStatus());
        return repository.save(oldData);
    }

    public void deleteComplaintById(Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "Complaint not found with id: " + id
            );
        }
        repository.deleteById(id);
    }
}