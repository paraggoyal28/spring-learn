package com.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class HelloWorldDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HelloWorldDemoApplication.class, args);
		
		System.out.println("Hello World");
	}

}
