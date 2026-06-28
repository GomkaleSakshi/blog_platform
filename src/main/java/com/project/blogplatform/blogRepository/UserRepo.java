package com.project.blogplatform.blogRepository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.blogplatform.blogEntity.User;

public interface UserRepo extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
}