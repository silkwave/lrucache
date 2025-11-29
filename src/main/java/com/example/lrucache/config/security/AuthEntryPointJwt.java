package com.example.lrucache.config.security;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

/**
 * 인증되지 않은 사용자 요청을 처리하는 진입점.
 * 유효한 자격 증명 없이 보호된 리소스에 액세스하려고 할 때 호출됩니다.
 */
@Component
@Slf4j
public class AuthEntryPointJwt implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException, ServletException {
        log.error("권한 없음 오류: {}", authException.getMessage());
        response.sendError(HttpServletResponse.SC_UNAUTHORIZED, "오류: 권한 없음");
    }
}
