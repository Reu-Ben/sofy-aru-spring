package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	@RequestMapping("/im/{name}")
	public String hi(@PathVariable("name") String name) {
		return "Hello " + name;
	}
}
