package com.softmelon.sofy.controller;

import com.softmelon.sofy.request.PasswordResetRequest;
import com.softmelon.sofy.request.PasswordUpdateRequest;
import com.softmelon.sofy.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class PasswordResetController {

    @Autowired
    UserService userService;

    @PostMapping("/forgot_password")
    public ResponseEntity<?> processForgotPassword(@RequestBody PasswordResetRequest passwordResetRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.processForgotPassword(passwordResetRequest));
    }

    @GetMapping("/reset_password")
    public ResponseEntity<?> getResetPassword(@RequestParam("token") String token) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.processResetPassword(token));
    }

    @PostMapping("/reset_password")
    public ResponseEntity<?> processResetPassword(@RequestBody PasswordUpdateRequest passwordUpdateRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updatePassword(passwordUpdateRequest));
    }
}
