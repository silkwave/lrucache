package com.example.lrucache.payload.response;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * JWT 인증 응답을 위한 DTO.
 * JWT 토큰, 타입, 사용자 ID, 사용자 이름, 역할을 포함합니다.
 */
@Data
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private Long id;
    private String username;
    private String role;
}
