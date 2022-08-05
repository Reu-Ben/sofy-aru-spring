package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.request.CreateUserRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.UserService;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/v1/users")
public class UserController {
	
	@Autowired
	private UserService userService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAllUsers(){
		return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
	}
	
	@DeleteMapping("/{userId}")
	public ResponseEntity<?> deleteUser(@PathVariable("userId") Long userId){
		userService.deleteUser(userId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}
	
	@PostMapping("/create")
	public ResponseEntity<?> createUser(@RequestBody CreateUserRequest createUserRequest){
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(createUserRequest));
	}
	
	@PostMapping("/test")
	public ResponseEntity<?> createUserDTO(@RequestBody UserDTO userDTO){
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(userDTO));
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> findUser(@PathVariable("id") Long id){
		UserDTO user = userService.read(id);
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}

	@GetMapping("/{userId}/user_information")
	public ResponseEntity<?> getUserInformation(@PathVariable("userId") Long userId) {
		return ResponseEntity.status(HttpStatus.OK).body(userService.getUserInformation(userId));
	}
	
}
