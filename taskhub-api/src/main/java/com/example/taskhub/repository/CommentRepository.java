package com.example.taskhub.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taskhub.domain.Comment;

public interface CommentRepository extends JpaRepository<Comment, UUID> {

    List<Comment> findAllByTaskIdOrderByCreatedAtAsc(UUID taskId);
}
