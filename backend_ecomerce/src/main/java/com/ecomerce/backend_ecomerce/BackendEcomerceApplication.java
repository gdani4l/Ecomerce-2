package com.ecomerce.backend_ecomerce;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class BackendEcomerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(BackendEcomerceApplication.class, args);
	}

}
