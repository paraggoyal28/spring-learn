package com.spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
	
	
	// ---> /hello 
	// ---> /orders
	// mappings from url to method
	@GetMapping("/hello")
	public String hello() {
		return "<h1>Hello World</h1>";
	}
}
