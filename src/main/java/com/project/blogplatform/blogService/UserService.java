package com.project.blogplatform.blogService;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.blogplatform.blogEntity.User;
import com.project.blogplatform.blogRepository.UserRepo;

@Service
public class UserService {

    @Autowired
    private UserRepo userRepo;

    // REGISTER USER
    public User register(User user) {

        Optional<User> existingUser = userRepo.findByEmail(user.getEmail());

        if (existingUser.isPresent()) {
            throw new RuntimeException("Email already exists");
        }

        return userRepo.save(user);
    }

    // LOGIN USER
    public String login(String email, String password) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getPassword().equals(password)) {
            return "Login Success";
        } else {
            return "Invalid Password";
        }
    }

    // GET ALL USERS
    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    // GET USER BY ID
    public User getUserById(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // DELETE USER
    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }
}