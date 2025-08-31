package com.example.API_REST_CLOUD;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@OpenAPIDefinition(servers = { @Server(url = "/", description = "Default Server URL")})
@SpringBootApplication
public class ApiRestCloudApplication {

	public static void main(String[] args) {
		SpringApplication.run(ApiRestCloudApplication.class, args);
	}

}
