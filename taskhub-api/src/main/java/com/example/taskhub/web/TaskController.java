package com.example.taskhub.web;

import java.security.Principal;
import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskhub.service.TaskService;
import com.example.taskhub.web.dto.TaskDtos.CommentCreateRequest;
import com.example.taskhub.web.dto.TaskDtos.CommentResponse;
import com.example.taskhub.web.dto.TaskDtos.TaskCreateRequest;
import com.example.taskhub.web.dto.TaskDtos.TaskResponse;
import com.example.taskhub.web.dto.TaskDtos.TaskStatusUpdateRequest;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/projects/{projectId}/tasks")
    public ResponseEntity<TaskResponse> createTask(@PathVariable UUID projectId, @Valid @RequestBody TaskCreateRequest request, Principal principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.createTask(projectId, request, principal.getName()));
    }

    @GetMapping("/projects/{projectId}/tasks")
    public ResponseEntity<List<TaskResponse>> listTasks(@PathVariable UUID projectId, Principal principal) {
        return ResponseEntity.ok(taskService.listTasksByProject(projectId, principal.getName()));
    }

    @PatchMapping("/tasks/{taskId}/status")
    public ResponseEntity<TaskResponse> updateStatus(@PathVariable UUID taskId, @Valid @RequestBody TaskStatusUpdateRequest request, Principal principal) {
        return ResponseEntity.ok(taskService.updateStatus(taskId, request, principal.getName()));
    }

    @PostMapping("/tasks/{taskId}/comments")
    public ResponseEntity<CommentResponse> addComment(@PathVariable UUID taskId, @Valid @RequestBody CommentCreateRequest request, Principal principal) {
        return ResponseEntity.status(HttpStatus.CREATED).body(taskService.addComment(taskId, request, principal.getName()));
    }

    @GetMapping("/tasks/{taskId}/comments")
    public ResponseEntity<List<CommentResponse>> listComments(@PathVariable UUID taskId, Principal principal) {
        return ResponseEntity.ok(taskService.listComments(taskId, principal.getName()));
    }
}
