package com.example.Task_1.DAO;

import java.util.List;
import org.springframework.stereotype.Component;
import com.example.Task_1.Model.FreelanceProject;
import com.example.Task_1.Repository.FreelanceProjectRepository;

@Component
public class FreelanceProjectDAO {
    private final FreelanceProjectRepository repository;

    FreelanceProjectDAO(FreelanceProjectRepository repository) {
        this.repository = repository;
    }

    public FreelanceProject saveProject(FreelanceProject project) {
        return repository.save(project);
    }

    public List<FreelanceProject> getAllProjects() {
        return repository.findAll();
    }

    public FreelanceProject GetProjectById(Long id) {
        return repository.findById(id).get();
    }

    public FreelanceProject updateProject(Long id, FreelanceProject project) {
        FreelanceProject oldData = repository.findById(id).orElseThrow();
        oldData.setProjectTitle(project.getProjectTitle());
        oldData.setClientName(project.getClientName());
        oldData.setTechnology(project.getTechnology());
        oldData.setProjectDescription(project.getProjectDescription());
        oldData.setBudget(project.getBudget());
        oldData.setDeadline(project.getDeadline());
        oldData.setProjectStatus(project.getProjectStatus());
        return repository.save(oldData);
    }

    public void deleteProjectById(Long id) {
        repository.deleteById(id);
    }
}