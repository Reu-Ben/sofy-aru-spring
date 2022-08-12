package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.exceptions.PagableException;
import com.softmelon.sofy.request.CreateUserRequest;
import com.softmelon.sofy.request.UserInformationUpdateRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.response.UserAccountDetailsResponse;
import com.softmelon.sofy.response.UserInformationResponse;
import com.softmelon.sofy.service.UserInformationService;
import com.softmelon.sofy.service.UserService;

@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin("*")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private UserInformationService userInformationService;

	@GetMapping("/findAll/{pageNo}/{pageSize}")
	public ResponseEntity<?> findAllUsers(@PathVariable("pageNo") int pageNo, @PathVariable("pageSize") int pageSize) throws PagableException   {
		return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers(pageNo, pageSize));
	}

	@DeleteMapping("/{userId}")
	public ResponseEntity<?> deleteUser(@PathVariable("userId") Long userId) {
		userService.deleteUser(userId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/create")
	public ResponseEntity<?> createUser(@RequestBody CreateUserRequest createUserRequest) {
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.create(createUserRequest));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> findByUserId(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(new UserAccountDetailsResponse(userService.read(id)));
	}

	@GetMapping("/{userId}/user_information")
	public ResponseEntity<?> getUserInformation(@PathVariable("userId") Long userId) {
		return ResponseEntity.status(HttpStatus.OK)
				.body(new UserInformationResponse(userInformationService.getUserInformation(userId)));
	}

	@PutMapping("/{userId}/user_information")
	public ResponseEntity<?> updateUserInformation(@PathVariable("userId") Long userId,
			@RequestBody UserInformationUpdateRequest updateRequest) {
		return ResponseEntity.status(HttpStatus.OK)
				.body(userInformationService.updateUserInformation(userId, updateRequest));
	}
}
