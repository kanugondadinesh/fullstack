package com.example.Task_1.Service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.example.Task_1.DAO.FreelanceProjectDAO;
import com.example.Task_1.Model.FreelanceProject;

@Service
public class FreelanceProjectServices {
    public final FreelanceProjectDAO dao;

    FreelanceProjectServices(FreelanceProjectDAO dao) {
        this.dao = dao;
    }

    public FreelanceProject saveProj(FreelanceProject project) {
        return dao.saveProject(project);
    }

    public List<FreelanceProject> getAllProj() {
        return dao.getAllProjects();
    }

    public FreelanceProject getProjById(Long id) {
        return dao.GetProjectById(id);
    }

    public FreelanceProject updateProje(Long id, FreelanceProject project) {
        return dao.updateProject(id, project);
    }

    public void deleteProjById(Long id) {
        dao.deleteProjectById(id);
    }
}