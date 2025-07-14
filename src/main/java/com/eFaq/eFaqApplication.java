package com.eFaq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.PropertySource;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@EnableJpaRepositories(basePackages = "com.eFaq.repository")
@EntityScan(basePackages = "com.eFaq.entity")
@PropertySource("classpath:commonmessages.properties")
@OpenAPIDefinition(info = @Info(title = "EFAQ API Documentation",version = "v1", description = "This API allows users to manage efaq registrations and related services. Please use the JWT token for authorization." ),
servers = {
		@Server(url = "https://testefaqapi.pmc.gov.in", description = "Production Server") })
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP, scheme = "bearer", bearerFormat = "JWT", description = "Enter 'Bearer ' [space] and then your token in the input below. Example: 'Bearer my-token'")
@SpringBootApplication
public class eFaqApplication 
{
	public static void main(String[] args) 
	{
		SpringApplication.run(eFaqApplication.class, args);
		logger.info("Appliation is Started in EFAQ .......................");

	}

}
