package com.example.Task_1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;

@SpringBootApplication
public class Task1Application {
	@GetMapping 
	public static void main(String[] args) {
		SpringApplication.run(Task1Application.class, args);
	} 

}
