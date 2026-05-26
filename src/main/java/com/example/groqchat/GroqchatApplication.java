package com.example.groqchat;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GroqchatApplication {

	public static void main(String[] args) {
		SpringApplication.run(GroqchatApplication.class, args);

		System.out.println("Server is running...");
	}

}
