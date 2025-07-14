package com.eFaq.config;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
	@Override
	public void addCorsMappings(CorsRegistry registry) {
	    registry.addMapping("/**")
	        .allowedOrigins("http://localhost:3000", "http://192.168.1.30:3000","http://192.168.1.30:8084") // Explicit origins
	        .allowedMethods("GET", "POST", "PUT", "DELETE")	        .allowedHeaders("*")
	      //  .allowCredentials(true) // Allow credentials (cookies, authorization headers, etc.)
	        .maxAge(3600); // Cache the preflight response for 1 hour
	}
	
}
