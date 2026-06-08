package com.ktradaugio.model.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JwtRes {
    private String fullName;
    private String accessToken;
    private String refreshToken;
    private String role;
}