package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Project;
import com.examly.springapp.service.ProjectService;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;
    public ProjectController(ProjectService projectService){
        this.projectService=projectService;
    }
    @PostMapping
    public ResponseEntity<Project>addProject(@RequestBody Project project){
        try {
            Project savedProject = projectService.storeProject(project);
            return ResponseEntity.status(201).body(savedProject);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    @GetMapping
    public ResponseEntity<List<Project>>getAllProjects(){
        try {
            List<Project> projects = projectService.getAllProjects();
            return ResponseEntity.status(200).body(projects);
        } catch (Exception e) {
            return ResponseEntity.status(404).build();
        }
    }
    @GetMapping("{id}")
    public ResponseEntity<Project> getProjectById(@PathVariable long id){
        Project projecttt = projectService.getProjectById(id);
        if(projecttt != null){
            return ResponseEntity.status(200).body(projecttt);
        }
        return ResponseEntity.status(404).build();
    }
    @PutMapping("{id}")
    public ResponseEntity<Project> updateProject(@PathVariable long id , @RequestBody Project projectDetails ){
        Project updatedProject = projectService.updateProject(id, projectDetails);
        return ResponseEntity.ok(updatedProject);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<Object> getProjectsByStatus(@PathVariable String status){
        List<Project> projectss = projectService.getProjectsByStatus(status);
        if(projectss.isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("No projects found with status: "+status);
        }
        return ResponseEntity.ok(projectss);
    }
}
