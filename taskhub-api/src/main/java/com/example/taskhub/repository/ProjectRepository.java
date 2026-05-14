package com.example.taskhub.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskhub.domain.Project;

public interface ProjectRepository extends JpaRepository<Project, UUID> {

    List<Project> findAllByOwnerEmailOrderByCreatedAtDesc(String email);
}
