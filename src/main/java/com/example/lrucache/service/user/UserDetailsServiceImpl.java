package com.example.lrucache.service.user;

import com.example.lrucache.domain.user.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * 사용자 상세 정보를 로드하는 서비스.
 * 실제 애플리케이션에서는 데이터베이스 등에서 사용자 정보를 가져와야 합니다.
 */
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 여기서는 임시 사용자를 반환합니다. 실제 애플리케이션에서는 데이터베이스에서 사용자 정보를 로드해야 합니다.
        if ("user".equals(username)) {
            return UserDetailsImpl.build(
                    1L,
                    "user",
                    passwordEncoder.encode("password"), // 실제 환경에서는 안전하게 저장된 암호화된 비밀번호를 사용해야 합니다.
                    List.of("ROLE_USER")
            );
        }
        throw new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + username);
    }
}
