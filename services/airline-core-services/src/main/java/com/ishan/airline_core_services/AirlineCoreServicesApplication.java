package com.ishan.airline_core_services;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class AirlineCoreServicesApplication {

	public static void main(String[] args) {
		SpringApplication.run(AirlineCoreServicesApplication.class, args);
	}

}
