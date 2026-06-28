package com.project.blogplatform.blogRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.blogplatform.blogEntity.Post;

public interface PostRepo extends JpaRepository<Post, Long> {

}
