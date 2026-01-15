package com.va.service;

import org.springframework.stereotype.Service;
import com.va.model.User;
import com.va.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User findByEmail(String email) {
        return repo.findByEmail(email);
    }

    public void save(User user) {
        repo.save(user);
    }
}
