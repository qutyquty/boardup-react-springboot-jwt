package com.example.boardup.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
	@Override
	// Spring MVC 레벨에서 CORS를 처리
	public void addCorsMappings(CorsRegistry registry) {
		registry.addMapping("/api/**")
			.allowedOrigins("http://localhost:5173", "http://localhost:3000") // 허용할 프론트엔드 도메인
			.allowedMethods("*")
			.allowedHeaders("*")
			.allowCredentials(true);
	}
}
