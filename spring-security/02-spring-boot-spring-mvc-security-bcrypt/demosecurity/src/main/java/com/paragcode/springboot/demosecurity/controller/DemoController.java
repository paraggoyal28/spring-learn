package com.paragcode.springboot.demosecurity.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {

    @GetMapping("/")
	public String showHome() {
		return "home";
	}

	// add another request mappings for /leaders
	@GetMapping("/leaders")
	public String showLeaders() {
		return "leaders";
	}

	// add a request mapping for /systems
	@GetMapping("/systems")
	public String showSystems() {
		return "systems";
	}

}
