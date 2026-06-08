package com.ktradaugio.service;

import com.ktradaugio.model.constant.Role;
import com.ktradaugio.model.entity.User;
import com.ktradaugio.model.dto.RegisterRequest;
import com.ktradaugio.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final RefreshTokenService refreshTokenService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public String register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username đã tồn tại");
        }
        User user = User.builder()
                .fullName(request.getFullName())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);

        return "Đăng ký tài khoản thành công";
    }

    public void logout(User currentUser) {
        refreshTokenService.deleteByUser(currentUser);
    }
}