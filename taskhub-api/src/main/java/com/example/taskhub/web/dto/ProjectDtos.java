package com.example.taskhub.web.dto;

import java.time.Instant;
import java.util.UUID;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public final class ProjectDtos {

    private ProjectDtos() {
    }

    public record ProjectCreateRequest(
            @NotBlank @Size(max = 120) String name,
            @Size(max = 1000) String description) {
    }

    public record ProjectResponse(
            UUID id,
            String name,
            String description,
            String ownerEmail,
            Instant createdAt,
            Instant updatedAt) {
    }
}
