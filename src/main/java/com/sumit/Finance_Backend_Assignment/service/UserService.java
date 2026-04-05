package com.sumit.Finance_Backend_Assignment.service;
import com.sumit.Finance_Backend_Assignment.Repository.UserRepository;
import com.sumit.Finance_Backend_Assignment.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repo;

    public User createUser(User user) {
        return repo.save(user);
    }

    public List<User> getAllUsers() {
        return repo.findAll();
    }

    public User updateUser(String id, User updatedUser) {
        User existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        existing.setUsername(updatedUser.getUsername());
        existing.setPassword(updatedUser.getPassword());
        existing.setRole(updatedUser.getRole());
        existing.setActive(updatedUser.isActive());

        return repo.save(existing);
    }

    public void deleteUser(String id) {
        repo.deleteById(id);
    }

    public User updateStatus(String id, boolean active) {
        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setActive(active);
        return repo.save(user);
    }
}