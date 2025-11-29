package com.example.lrucache.web;

import com.example.lrucache.config.security.JwtTokenProvider;
import com.example.lrucache.domain.user.UserDetailsImpl;
import com.example.lrucache.payload.request.LoginRequest;
import com.example.lrucache.payload.response.JwtResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 인증 관련 HTTP 요청을 처리하는 컨트롤러 클래스.
 * 사용자 로그인 및 JWT 토큰 발급을 담당합니다.
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    /**
     * 사용자 로그인 요청을 처리하고 JWT 토큰을 발급합니다.
     *
     * @param loginRequest 로그인 요청 DTO (사용자 이름, 비밀번호)
     * @return JWT 토큰 및 사용자 정보를 포함하는 응답 엔티티
     */
    @PostMapping("/signin")
    public ResponseEntity<JwtResponse> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        log.info("로그인 시도: {}", loginRequest.getUsername());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = jwtTokenProvider.generateJwtToken(authentication);

        UserDetailsImpl userDetails = (UserDetailsImpl) authentication.getPrincipal();
        List<String> roles = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .toList();

        log.info("사용자 {} 로그인 성공, 역할: {}", userDetails.getUsername(), roles);
        return ResponseEntity.ok(new JwtResponse(jwt, "Bearer", userDetails.getId(),
                                                 userDetails.getUsername(), roles.get(0))); // 단일 역할 가정
    }
}
