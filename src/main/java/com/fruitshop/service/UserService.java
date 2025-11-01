package com.fruitshop.service;

import com.fruitshop.model.User;
import com.fruitshop.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User register(User user) {
        String hashed = BCrypt.hashpw(user.getPassword(), BCrypt.gensalt());
        user.setPassword(hashed);
        return repo.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return repo.findByUsername(username);
    }

    public boolean checkLogin(String username, String rawPassword) {
        Optional<User> op = repo.findByUsername(username);
        if (op.isEmpty()) return false;
        return BCrypt.checkpw(rawPassword, op.get().getPassword());
    }
}
