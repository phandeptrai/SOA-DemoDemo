package com.soademo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.soademo.utils.JwtInterceptor;


@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.soademo.controllers")
public class WebMvcConfig implements WebMvcConfigurer{

    @Bean
    public JwtInterceptor jwtInterceptor() {
        return new JwtInterceptor();
    }
	
	@Bean
	public MappingJackson2HttpMessageConverter jacksonMessageConverter() {
		return new MappingJackson2HttpMessageConverter();
	}
	
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor())
                .addPathPatterns("/api/**") // bảo vệ tất cả endpoint /api/**
                .excludePathPatterns("/auth/**"); // cho phép login mà không cần JWT
    }

	
}