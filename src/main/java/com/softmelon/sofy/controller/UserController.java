package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.exceptions.PagableException;
import com.softmelon.sofy.request.CreateUserRequest;
import com.softmelon.sofy.request.UpdateAvatarRequest;
import com.softmelon.sofy.request.UpdateUserPassword;
import com.softmelon.sofy.request.UpdateUserRequest;
import com.softmelon.sofy.request.UserInformationUpdateRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.response.UserAccountDetailsResponse;
import com.softmelon.sofy.response.UserInformationResponse;
import com.softmelon.sofy.response.UserResponse;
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

	@PutMapping("/update/{id}")
	public ResponseEntity<?> updateUser(@PathVariable("id") Long id, @RequestBody UpdateUserRequest request) {
		userService.updateUser(request, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}
	@PutMapping("/update-password/{id}")
	public ResponseEntity<?> updateUserPassword(@PathVariable("id") Long id, @RequestBody UpdateUserPassword request) {
		userService.updateUserPassword(request, id);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/findAll/{pageNo}/{pageSize}")
	public ResponseEntity<?> findAllUsers(@PathVariable("pageNo") int pageNo, @PathVariable("pageSize") int pageSize)
			throws PagableException {
		return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers(pageNo, pageSize));
	}

	@DeleteMapping("/{userId}")
	public ResponseEntity<?> deleteUser(@PathVariable("userId") Long userId) {
		userService.deleteUser(userId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/create")
	public ResponseEntity<?> createUser(@RequestBody CreateUserRequest createUserRequest) {
		userService.create(createUserRequest);
		return ResponseEntity.status(HttpStatus.CREATED).body(CustomResponseBuilder.build("status", true));
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> findByUserId(@PathVariable("id") Long id) {
		return ResponseEntity.status(HttpStatus.OK).body(new UserAccountDetailsResponse(userService.read(id)));
	}
	
	@GetMapping("/user-information/{userId}")
	public ResponseEntity<?> getUserInformationUpdate(@PathVariable("userId") Long userId) {
		return ResponseEntity.status(HttpStatus.OK)
				.body(userService.userRead(userId));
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

	@GetMapping("/search-users")
	public ResponseEntity<?> searchUsers(@RequestParam(value = "query", required = false) String query,
			Pageable pageable) {
		return ResponseEntity.status(HttpStatus.OK).body(userService.search(query, pageable));
	}

	@PatchMapping("/{userId}/upload-avatar")
	public ResponseEntity<?> updateAvatar(@PathVariable("userId") Long userId,
			@RequestBody UpdateAvatarRequest updateAvatarRequest) {
		userService.updateAvatar(userId, updateAvatarRequest);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("message", "avatar updated"));
	}

	@DeleteMapping("/{userId}/remove-avatar")
	public ResponseEntity<?> removeAvatar(@PathVariable("userId") Long userId) {
		userService.deleteAvatar(userId);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", "avatar removed"));
	}

	@GetMapping("/project-managers")
	public ResponseEntity<?> getAllProjectManagers() {
		return ResponseEntity.status(HttpStatus.OK).body(userService.getProjectManagers());
	}

	@GetMapping("/{userId}/avatar")
	public ResponseEntity<?> getAvatar(@PathVariable("userId") Long userId) {
		// new UserAvatarResponse(userService.read(userId)
		return ResponseEntity.status(HttpStatus.OK).body(null);
	}
}