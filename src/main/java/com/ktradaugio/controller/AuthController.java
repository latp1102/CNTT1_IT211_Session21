package com.ktradaugio.controller;

import com.ktradaugio.model.entity.User;
import com.ktradaugio.model.dto.RegisterRequest;
import com.ktradaugio.repository.UserRepository;
import com.ktradaugio.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;
    private final UserRepository userRepository;
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {
        String message = authService.register(request);
        return ResponseEntity.ok(
                Map.of("message", message)
        );
    }
    @PostMapping("/logout")
    public ResponseEntity<?> logout(Authentication authentication) {
        String username = authentication.getName();
        User currentUser = userRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Không tìm thấy user hiện tại"));
        authService.logout(currentUser);
        return ResponseEntity.ok(Map.of("message", "Đăng xuất thành công. Toàn bộ refresh token đã bị thu hồi."));
    }
}
