package com.example.saffron;

import com.example.saffron.Model.User;
import com.example.saffron.Repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SaffronApplication {

	public static void main(String[] args) {
		SpringApplication.run(SaffronApplication.class, args);
	}

	@Bean
	CommandLineRunner initDatabase(UserRepository userRepository) {
		return args -> {
			if (userRepository.count() == 0) {
				User testUser = new User();
				testUser.setUsername("SaffronFan");
				testUser.setEmail("fan@princess.com");
				userRepository.save(testUser);
				System.out.println("Test user created with ID: " + testUser.getId());
			} else {
				System.out.println("Test user already exists.");
			}
		};
	}
}
