package com.examly.springapp.service;


import java.util.List;


import org.springframework.stereotype.Service;

import com.examly.springapp.model.Project;
import com.examly.springapp.repository.ProjectRepo;

@Service
public class ProjectService {
    private final ProjectRepo repo;
    public ProjectService(ProjectRepo repo){
        this.repo=repo;
    }
    public Project storeProject(Project project){
        return repo.save(project);
    }
    public List<Project> getAllProjects(){
        return repo.findAll();
    }
    public Project getProjectById(long projectId){
        return repo.findById(projectId).orElse(null);
    }

    public Project updateProject(Long id, Project updatedProject){
        Project existingProject = repo.findById(id).orElseThrow(()->new RuntimeException("Project not found"));
        existingProject.setDescription(updatedProject.getDescription());
        existingProject.setProjectName(updatedProject.getProjectName());
        existingProject.setStatus(updatedProject.getStatus());
        return repo.save(existingProject);
    }

    public List<Project> getProjectsByStatus(String status){
        return repo.findByStatus(status);
    }



}
