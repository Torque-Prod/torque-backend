package com.example.demo.service;

import com.example.demo.dto.RegisterRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.repository.RoleRepository;
import com.example.demo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    // --- existing methods (preserved) ---

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    // --- new methods ---

    public List<UserDto> getAllUsersDto() {
        return userRepository.findAll().stream().map(user -> {
            Long roleId = null;
            String roleName = null;
            if (user.getRole() != null) {
                roleId = user.getRole().getId();
                roleName = user.getRole().getName();
            }
            return new UserDto(user.getId(), user.getUsername(), roleId, roleName, user.getBranchLocation());
        }).collect(Collectors.toList());
    }

    public UserDto createUserWithRole(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        Role role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found: " + request.getRoleId()));
        user.setRole(role);
        user.setBranchLocation(request.getBranchLocation());
        User saved = userRepository.save(user);
        return new UserDto(saved.getId(), saved.getUsername(), role.getId(), role.getName(), saved.getBranchLocation());
    }

    public UserDto updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
        if (request.getRoleId() != null) {
            Role role = roleRepository.findById(request.getRoleId())
                    .orElseThrow(() -> new RuntimeException("Role not found: " + request.getRoleId()));
            user.setRole(role);
        }
        if (request.getBranchLocation() != null) {
            user.setBranchLocation(request.getBranchLocation());
        }
        User saved = userRepository.save(user);
        Long roleId = saved.getRole() != null ? saved.getRole().getId() : null;
        String roleName = saved.getRole() != null ? saved.getRole().getName() : null;
        return new UserDto(saved.getId(), saved.getUsername(), roleId, roleName, saved.getBranchLocation());
    }

    public void resetPassword(Long id, String newPassword) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found: " + id);
        }
        userRepository.deleteById(id);
    }
}
