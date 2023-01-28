package com.softmelon.sofy.security.api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.request.PasswordResetRequest;
import com.softmelon.sofy.request.ResetPasswordRequestV2;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.service.UserService;

@RestController
@CrossOrigin("*")
public class PasswordResetController {

	@Autowired
	private UserService userService;

	@Value("${app.frontend.url}")
	private String frontendUrl;

	@PostMapping("/forgot_password")
	public ResponseEntity<?> processForgotPassword(@RequestBody PasswordResetRequest passwordResetRequest) {
		userService.processForgotPassword(passwordResetRequest);
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

	@PostMapping("/reset_password")
	public ResponseEntity<?> getResetPassword(@RequestBody ResetPasswordRequestV2 req) {
		System.out.println("I'v been called");
		userService.changeUserPassword(req.getToken(), req.getNewPassword(), req.getEmail());
		return ResponseEntity.status(HttpStatus.OK).body(CustomResponseBuilder.build("status", true));
	}

}
