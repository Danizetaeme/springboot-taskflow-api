package com.example.taskhub.web.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import com.example.taskhub.domain.TaskPriority;
import com.example.taskhub.domain.TaskStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public final class TaskDtos {

    private TaskDtos() {
    }

    public record TaskCreateRequest(
            @NotBlank @Size(max = 150) String title,
            @Size(max = 2000) String description,
            @NotNull TaskPriority priority,
            LocalDate dueDate,
            UUID assigneeId) {
    }

    public record TaskStatusUpdateRequest(@NotNull TaskStatus status) {
    }

    public record CommentCreateRequest(@NotBlank @Size(max = 2000) String content) {
    }

    public record TaskResponse(
            UUID id,
            String title,
            String description,
            TaskStatus status,
            TaskPriority priority,
            LocalDate dueDate,
            UUID projectId,
            String assigneeEmail,
            Instant createdAt,
            Instant updatedAt) {
    }

    public record CommentResponse(
            UUID id,
            String content,
            String authorEmail,
            Instant createdAt) {
    }
}
