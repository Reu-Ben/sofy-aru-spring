package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.UserInformationService;
import com.softmelon.sofy.service.UserService;


@RestController
@RequestMapping("/api/v1/users")
public class UserController {

	@Autowired
	private UserService userService;
	
	@Autowired
	private UserInformationService userInformationService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAllUsers() {
		return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
	}

	@DeleteMapping("/{userId}")
	public ResponseEntity<?> deleteUser(@PathVariable("userId") Long userId) {
		userService.deleteUser(userId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/{userId}/userInformation")
	public ResponseEntity<?> getUserInformation(@PathVariable("userId") Long userId) {
		return ResponseEntity.status(HttpStatus.OK).body(userService.getUserInformation(userId));
	}
	
	@GetMapping("/userInfo")
	public ResponseEntity<?> findAllUserInformation(){
		return ResponseEntity.ok(userInformationService.getUser());
	}
	
}
