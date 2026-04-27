package com.example.config;

import com.example.security.SessionAuthInterceptor;
import com.example.security.SessionInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private SessionAuthInterceptor sessionAuthInterceptor;

    @Autowired
    private SessionInterceptor sessionInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // Protect UI pages - must be logged in via session
        registry.addInterceptor(sessionAuthInterceptor)
                .addPathPatterns(
                        "/dashboard",
                        "/register",
                        "/register/**",
                        "/products",
                        "/products/**"
                )
                .excludePathPatterns("/login", "/logout", "/signup");

        // Protect API endpoints - checks jwtToken in session
        registry.addInterceptor(sessionInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns("/api/auth/**");
    }
}