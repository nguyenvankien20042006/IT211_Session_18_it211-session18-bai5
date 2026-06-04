package com.example.bai5.service;

import com.example.bai5.model.dto.request.UpdateRoleRequest;
import com.example.bai5.model.entity.User;
import com.example.bai5.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private final UserRepository userRepository;

    public User updateRole(Long id, UpdateRoleRequest role) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        user.setRole(role.getRole());
        return userRepository.save(user);
    }
}
