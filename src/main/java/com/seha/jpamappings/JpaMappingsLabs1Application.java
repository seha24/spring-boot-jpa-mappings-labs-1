package com.seha.jpamappings;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class JpaMappingsLabs1Application {

	public static void main(String[] args) {
		SpringApplication.run(JpaMappingsLabs1Application.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(String[] args) {

		return runner -> {
			System.out.println("app init...");
		};

	}

}
