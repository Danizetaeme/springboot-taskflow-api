package com.example.taskhub.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.taskhub.domain.AppUser;
import com.example.taskhub.domain.Comment;
import com.example.taskhub.domain.Project;
import com.example.taskhub.domain.Task;
import com.example.taskhub.domain.TaskPriority;
import com.example.taskhub.domain.TaskStatus;
import com.example.taskhub.exception.NotFoundException;
import com.example.taskhub.repository.AppUserRepository;
import com.example.taskhub.repository.CommentRepository;
import com.example.taskhub.repository.TaskRepository;
import com.example.taskhub.web.dto.TaskDtos.CommentCreateRequest;
import com.example.taskhub.web.dto.TaskDtos.CommentResponse;
import com.example.taskhub.web.dto.TaskDtos.TaskCreateRequest;
import com.example.taskhub.web.dto.TaskDtos.TaskResponse;
import com.example.taskhub.web.dto.TaskDtos.TaskStatusUpdateRequest;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final CommentRepository commentRepository;
    private final AppUserRepository appUserRepository;
    private final ProjectService projectService;

    public TaskService(TaskRepository taskRepository, CommentRepository commentRepository, AppUserRepository appUserRepository, ProjectService projectService) {
        this.taskRepository = taskRepository;
        this.commentRepository = commentRepository;
        this.appUserRepository = appUserRepository;
        this.projectService = projectService;
    }

    public TaskResponse createTask(UUID projectId, TaskCreateRequest request, String ownerEmail) {
        Project project = projectService.getOwnedProjectEntity(projectId, ownerEmail);
        AppUser assignee = request.assigneeId() == null ? null : appUserRepository.findById(request.assigneeId())
                .orElseThrow(() -> new NotFoundException("Assignee not found"));

        Task task = new Task(
                request.title(),
                request.description(),
                TaskStatus.TODO,
                request.priority() == null ? TaskPriority.MEDIUM : request.priority(),
                request.dueDate(),
                project,
                assignee);
        Task savedTask = taskRepository.save(task);
        return toResponse(savedTask);
    }

    @Transactional(readOnly = true)
    public List<TaskResponse> listTasksByProject(UUID projectId, String ownerEmail) {
        projectService.getOwnedProjectEntity(projectId, ownerEmail);
        return taskRepository.findAllByProjectIdOrderByCreatedAtDesc(projectId).stream()
                .map(this::toResponse)
                .toList();
    }

    public TaskResponse updateStatus(UUID taskId, TaskStatusUpdateRequest request, String ownerEmail) {
        Task task = getOwnedTask(taskId, ownerEmail);
        task.setStatus(request.status());
        return toResponse(taskRepository.save(task));
    }

    public CommentResponse addComment(UUID taskId, CommentCreateRequest request, String authorEmail) {
        Task task = getOwnedTask(taskId, authorEmail);
        AppUser author = appUserRepository.findByEmail(authorEmail)
                .orElseThrow(() -> new NotFoundException("Author not found"));
        Comment comment = new Comment(request.content(), task, author);
        Comment savedComment = commentRepository.save(comment);
        return toCommentResponse(savedComment);
    }

    @Transactional(readOnly = true)
    public List<CommentResponse> listComments(UUID taskId, String ownerEmail) {
        getOwnedTask(taskId, ownerEmail);
        return commentRepository.findAllByTaskIdOrderByCreatedAtAsc(taskId).stream()
                .map(this::toCommentResponse)
                .toList();
    }

    private Task getOwnedTask(UUID taskId, String ownerEmail) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new NotFoundException("Task not found"));
        if (!task.getProject().getOwner().getEmail().equalsIgnoreCase(ownerEmail)) {
            throw new NotFoundException("Task not found");
        }
        return task;
    }

    private TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getStatus(),
                task.getPriority(),
                task.getDueDate(),
                task.getProject().getId(),
                task.getAssignee() == null ? null : task.getAssignee().getEmail(),
                task.getCreatedAt(),
                task.getUpdatedAt());
    }

    private CommentResponse toCommentResponse(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getContent(),
                comment.getAuthor().getEmail(),
                comment.getCreatedAt());
    }
}
