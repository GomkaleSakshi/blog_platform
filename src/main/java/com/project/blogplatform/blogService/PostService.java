package com.project.blogplatform.blogService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.blogplatform.blogEntity.Post;
import com.project.blogplatform.blogRepository.PostRepo;

@Service
public class PostService {

    @Autowired
    private PostRepo postRepo;

    public Post savePost(Post post) {
        return postRepo.save(post);
    }

    public List<Post> getAllPosts() {
        return postRepo.findAll();
    }

    public Post getPost(Long id) {
        return postRepo.findById(id).orElse(null);
    }

    public void deletePost(Long id) {
        postRepo.deleteById(id);
    }
}