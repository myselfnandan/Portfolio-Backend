package com.portfolio.Personal_Portfolio.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
            .allowedOrigins("http://localhost:3000/",
            "https://preview--panda-welcome-login.lovable.app",
            "https://aa4f650e-6096-4d4d-a5fa-07ffd75ee976.lovableproject.com"
            )
            .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
            .allowCredentials(false)
            .allowedHeaders("*");
    }
}

