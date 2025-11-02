package com.example.REST_DEMO.service;

import com.example.REST_DEMO.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import com.example.REST_DEMO.repository.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @PostConstruct
    public void init() {
        userRepository.createTableIfNotExists();
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User updateUser(Long id, User updatedUser) {
        int rows = userRepository.update(id, updatedUser);
        if (rows == 0) {
            throw new RuntimeException("User not found with id " + id);
        }
        updatedUser.setId(id);
        return updatedUser;
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}
