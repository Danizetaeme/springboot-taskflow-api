package com.example.taskhub.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskhub.domain.Task;
import com.example.taskhub.domain.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, UUID> {

    List<Task> findAllByProjectIdOrderByCreatedAtDesc(UUID projectId);

    List<Task> findAllByStatus(TaskStatus status);
}
