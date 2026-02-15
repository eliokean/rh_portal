package com.example.demojava;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;

@SpringBootApplication
@EnableMethodSecurity
public class DemojavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemojavaApplication.class, args);
	}

}
