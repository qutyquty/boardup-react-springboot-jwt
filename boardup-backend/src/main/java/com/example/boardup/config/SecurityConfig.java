package com.example.boardup.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.boardup.security.filter.JwtAuthenticationFilter;
import com.example.boardup.security.filter.JwtRequestFilter;
import com.example.boardup.security.provider.JwtProvider;
import com.example.boardup.service.UserDetailServiceImpl;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true, securedEnabled = true)
public class SecurityConfig {
	@Autowired
	private UserDetailServiceImpl userDetailServiceImpl;
	@Autowired
	private JwtProvider jwtProvider;
	private AuthenticationManager authenticationManager;

	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration)
			throws Exception {
		this.authenticationManager = authenticationConfiguration.getAuthenticationManager();
		return authenticationManager;
	}

	// OK : (version : after SpringSecurity 5.4 ⬆)
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		// 폼 기반 로그인 비활성화
		http.formLogin(login -> login.disable());

		// HTTP 기본 인증 비활성화
		http.httpBasic(basic -> basic.disable());

		// CSRF(Cross-Site Request Forgery) 공격 방어 기능 비활성화
		http.csrf(csrf -> csrf.disable());

		// [개선] CORS 설정 추가
		http.cors(cors -> cors.configurationSource(corsConfigurationSource()));

		// 세션 관리 정책 설정: STATELESS로 설정하면 서버는 세션을 생성하지 않음
		// 🔐 세션을 사용하여 인증하지 않고, JWT 를 사용하여 인증하기 때문에, 세션 불필요
		http.sessionManagement(management -> management.sessionCreationPolicy(SessionCreationPolicy.STATELESS));

		// [개선] URL 권한 규칙 추가
		http.authorizeHttpRequests(authorize -> authorize.requestMatchers(HttpMethod.POST, "/login").permitAll() // 로그인
				.requestMatchers(HttpMethod.POST, "/users").permitAll() // 회원가입
				.requestMatchers(HttpMethod.GET, "/users/info").authenticated() // 회원 정보
				.requestMatchers(HttpMethod.PUT, "/users").authenticated() // 회원 수정
				.requestMatchers(HttpMethod.DELETE, "/users/**").authenticated() // 회원 삭제
				.anyRequest().permitAll());

		// ✅ 사용자 정의 인증 설정
		http.userDetailsService(userDetailServiceImpl);

		// 필터 설정
		// ✅ JWT 요청 필터 설정 1️⃣
		// ✅ JWT 인증 필터 설정 2️⃣
		JwtAuthenticationFilter jwtAuthenticationFilter 
			= new JwtAuthenticationFilter(authenticationManager, jwtProvider);
		JwtRequestFilter jwtRequestFilter 
			= new JwtRequestFilter(authenticationManager, jwtProvider);

		http.addFilterAt(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
				.addFilterBefore(jwtRequestFilter, UsernamePasswordAuthenticationFilter.class);

		// 구성이 완료된 SecurityFilterChain을 반환합니다.
		return http.build();
	}

	// 비밀번호 암호화 빈 등록
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	/**
	 * CORS 설정 - 프론트엔드(localhost:5173) 허용
	 */
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		configuration.setAllowedOrigins(Arrays.asList("http://localhost:5173", "http://127.0.0.1:5173"));
		configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS"));
		configuration.setAllowedHeaders(Arrays.asList("Authorization", "Content-Type"));
		configuration.setExposedHeaders(Arrays.asList("Authorization")); // JWT 응답 헤더 노출
		configuration.setAllowCredentials(true);

		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**", configuration);
		return source;
	}
}
