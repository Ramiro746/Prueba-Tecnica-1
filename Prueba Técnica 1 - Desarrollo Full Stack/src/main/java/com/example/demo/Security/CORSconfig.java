package com.example.demo.Security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class CORSconfig{
    
    
    @Bean
    //Si de momento no uso Spring Security basta con webmvc
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                    .allowedOriginPatterns("http://localhost:*")
                    .allowedMethods("GET", "POST", "DELETE", "PUT")
                    .allowedHeaders("*")
                    .allowCredentials(true);
            }
        };
    }
}
