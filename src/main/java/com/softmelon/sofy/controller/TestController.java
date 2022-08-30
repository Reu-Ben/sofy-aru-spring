package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

public class TestController {

	@GetMapping("/im/{name}")
	public String hi(@PathVariable("name") String name) {
		return "Hello " + name;
	}
}
