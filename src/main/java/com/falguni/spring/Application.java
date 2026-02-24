package com.falguni.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//@RestController
@SpringBootApplication //Spring boot annotation contains main method that run this class.
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}
}

