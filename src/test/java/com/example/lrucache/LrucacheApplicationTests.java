package com.example.lrucache;

import com.example.lrucache.config.security.AuthEntryPointJwt;
import com.example.lrucache.config.security.AuthTokenFilter;
import com.example.lrucache.config.security.JwtTokenProvider;
import com.example.lrucache.service.user.UserDetailsServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
class LrucacheApplicationTests {

	@MockBean
	private UserDetailsServiceImpl userDetailsService;

	@MockBean
	private AuthEntryPointJwt authEntryPointJwt;

	@MockBean
	private AuthTokenFilter authTokenFilter;

	@MockBean
	private AuthenticationManager authenticationManager;

	@MockBean
	private JwtTokenProvider jwtTokenProvider;

	@MockBean
	private PasswordEncoder passwordEncoder;

	@Test
	void contextLoads() {
	}

}
