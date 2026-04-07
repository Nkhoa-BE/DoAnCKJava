package com.example.BabyShop.service;

import com.example.BabyShop.entity.User;
import com.example.BabyShop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    // PasswordEncoder sẽ tạo ở SecurityConfig, Spring tự inject vào đây

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user ID: " + id));
    }

    // Đăng ký tài khoản mới
    public User registerUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email đã được đăng ký!");
        }
        // Mã hóa password trước khi lưu vào DB
        // KHÔNG BAO GIỜ lưu password dạng plain text
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(User.Role.USER);
        user.setEnabled(true);
        return userRepository.save(user);
    }

    // Khóa / mở tài khoản
    public void toggleUserStatus(Long id) {
        User user = getUserById(id);
        // Đảo ngược trạng thái: true → false, false → true
        user.setEnabled(!user.getEnabled());
        userRepository.save(user);
    }
}