package com.example.taskhub.web;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskhub.service.ProjectService;
import com.example.taskhub.web.dto.ProjectDtos.ProjectCreateRequest;
import com.example.taskhub.web.dto.ProjectDtos.ProjectResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> create(@Valid @RequestBody ProjectCreateRequest request, Principal principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.createProject(request, principal.getName()));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> listMine(Principal principal) {
        return ResponseEntity.ok(projectService.listMyProjects(principal.getName()));
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponse> getById(@PathVariable UUID projectId, Principal principal) {
        return ResponseEntity.ok(projectService.getProject(projectId, principal.getName()));
    }
}
