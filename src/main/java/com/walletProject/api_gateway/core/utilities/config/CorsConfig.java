package com.walletProject.api_gateway.core.utilities.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.CorsWebFilter;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
public class CorsConfig {

    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration corsConfig = new CorsConfiguration();
        
        // React'in çalıştığı adrese izin veriyoruz (Vite portun 5175 olmuş, onu ekledik)
        corsConfig.setAllowedOrigins(Arrays.asList("http://localhost:5173", "http://localhost:5175")); 
        
        // Hangi HTTP metodlarına izin verilecek?
        corsConfig.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "HEAD"));
        
        // Hangi Header'ların geçişine izin verilecek? (Token, Content-Type vs.)
        corsConfig.setAllowedHeaders(Arrays.asList("origin", "content-type", "accept", "authorization", "cookie"));
        
        // Kimlik doğrulama bilgilerinin (Cookie, Authorization header) geçişine izin ver
        corsConfig.setAllowCredentials(true);
        
        // Preflight isteklerinin tarayıcıda ne kadar süre (saniye) önbellekte tutulacağı
        corsConfig.setMaxAge(3600L); 

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        // Bu ayarları Gateway'e gelen TÜM rotalar ("/**") için uygula
        source.registerCorsConfiguration("/**", corsConfig);
        return new CorsWebFilter(source);
    }
}
