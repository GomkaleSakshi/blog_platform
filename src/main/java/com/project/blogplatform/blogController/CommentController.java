package com.project.blogplatform.blogController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.project.blogplatform.blogEntity.Comment;
import com.project.blogplatform.blogEntity.Post;
import com.project.blogplatform.blogEntity.User;
import com.project.blogplatform.blogRepository.CommentRepo;
import com.project.blogplatform.blogRepository.PostRepo;
import com.project.blogplatform.blogRepository.UserRepo;

@RestController
@RequestMapping("/api/comments")
@CrossOrigin("*")
public class CommentController {

    @Autowired
    private CommentRepo commentRepository;

    @Autowired
    private PostRepo postRepository;

    @Autowired
    private UserRepo userRepository;

    @PostMapping("/{postId}/{userId}")
    public Comment addComment(@PathVariable Long postId,
                              @PathVariable Long userId,
                              @RequestBody Comment comment) {

        Post post = postRepository.findById(postId).orElse(null);
        User user = userRepository.findById(userId).orElse(null);

        if (post == null || user == null) {
            throw new RuntimeException("Post or User not found");
        }

        comment.setPost(post);
        comment.setUser(user);

        return commentRepository.save(comment);
    }

    @GetMapping
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    @DeleteMapping("/{id}")
    public String deleteComment(@PathVariable Long id) {
        commentRepository.deleteById(id);
        return "Comment deleted successfully";
    }
}