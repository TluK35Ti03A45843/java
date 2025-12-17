package com.sale.backend.controller;

import com.sale.backend.entity.User;
import com.sale.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            return ResponseEntity.badRequest().body(Map.of("message", "Tên đăng nhập đã tồn tại!"));
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        
        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("USER");
        }
        
        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "Đăng ký thành công!"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");

        User user = userRepository.findByUsername(username);

        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
            
            String dummyToken = "jwt-token-for-" + user.getUsername();

            // SỬA ĐỔI TẠI ĐÂY: Thêm trường "id" vào Map trả về cho Frontend
            return ResponseEntity.ok(Map.of(
                "id", user.getId(), // Thêm dòng này để Frontend lưu được ID
                "token", dummyToken,
                "username", user.getUsername(),
                "role", user.getRole(),
                "fullName", user.getFullName()
            ));
        }

        return ResponseEntity.status(401).body(Map.of("message", "Tài khoản hoặc mật khẩu không chính xác!"));
    }
}