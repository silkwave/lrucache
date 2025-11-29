package com.example.lrucache.payload.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 로그인 요청을 위한 DTO.
 * 사용자 이름과 비밀번호를 포함합니다.
 */
@Data
public class LoginRequest {
    @NotBlank
    private String username;

    @NotBlank
    private String password;
}
