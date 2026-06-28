package com.project.blogplatform.blogRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.blogplatform.blogEntity.Comment;

public interface CommentRepo extends JpaRepository<Comment, Long> {

}
