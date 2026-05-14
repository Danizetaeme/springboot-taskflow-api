package com.example.taskhub.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.taskhub.domain.AppUser;
import com.example.taskhub.domain.Project;
import com.example.taskhub.exception.NotFoundException;
import com.example.taskhub.repository.AppUserRepository;
import com.example.taskhub.repository.ProjectRepository;
import com.example.taskhub.web.dto.ProjectDtos.ProjectCreateRequest;
import com.example.taskhub.web.dto.ProjectDtos.ProjectResponse;

@Service
@Transactional
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final AppUserRepository appUserRepository;

    public ProjectService(ProjectRepository projectRepository, AppUserRepository appUserRepository) {
        this.projectRepository = projectRepository;
        this.appUserRepository = appUserRepository;
    }

    public ProjectResponse createProject(ProjectCreateRequest request, String ownerEmail) {
        AppUser owner = appUserRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new NotFoundException("Owner not found"));
        Project project = new Project(request.name(), request.description(), owner);
        Project savedProject = projectRepository.save(project);
        return toResponse(savedProject);
    }

    @Transactional(readOnly = true)
    public List<ProjectResponse> listMyProjects(String ownerEmail) {
        return projectRepository.findAllByOwnerEmailOrderByCreatedAtDesc(ownerEmail).stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ProjectResponse getProject(UUID projectId, String ownerEmail) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new NotFoundException("Project not found"));
        if (!project.getOwner().getEmail().equalsIgnoreCase(ownerEmail)) {
            throw new NotFoundException("Project not found");
        }
        return toResponse(project);
    }

    @Transactional(readOnly = true)
    public Project getOwnedProjectEntity(UUID projectId, String ownerEmail) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new NotFoundException("Project not found"));
        if (!project.getOwner().getEmail().equalsIgnoreCase(ownerEmail)) {
            throw new NotFoundException("Project not found");
        }
        return project;
    }

    private ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.getId(),
                project.getName(),
                project.getDescription(),
                project.getOwner().getEmail(),
                project.getCreatedAt(),
                project.getUpdatedAt());
    }
}
