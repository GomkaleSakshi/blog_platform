package com.project.blogplatform.blogService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.blogplatform.blogEntity.Comment;
import com.project.blogplatform.blogRepository.CommentRepo;

@Service
public class CommentService {

    @Autowired
    private CommentRepo commentRepo;

    public Comment saveComment(Comment comment) {
        return commentRepo.save(comment);
    }

    public List<Comment> getAllComments() {
        return commentRepo.findAll();
    }
}