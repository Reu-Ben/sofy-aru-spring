package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.service.UserService;

@RestController
@RequestMapping("/api/v1/user")
public class UserController {
	
	@Autowired
	private UserService userService;

	@GetMapping("/test")
	public String test() 
	{
		return  userService.read(1L).getName();
	}
	
	@GetMapping("/read/{id}")
	public ResponseEntity<UserDTO> userRead(@PathVariable("id") long id)
	{
		UserDTO user = userService.read(id);
		return ResponseEntity.ok(user);
	}
}
