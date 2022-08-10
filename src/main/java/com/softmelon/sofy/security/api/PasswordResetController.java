package com.softmelon.sofy.security.api;

import com.softmelon.sofy.exceptions.UserNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.softmelon.sofy.request.PasswordResetRequest;
import com.softmelon.sofy.request.PasswordUpdateRequest;
import com.softmelon.sofy.service.UserService;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@RestController
@CrossOrigin("*")
@Slf4j
public class PasswordResetController {

    @Autowired
    private UserService userService;

    @Value("${app.frontend.url}")
    private String frontendUrl;

    @PostMapping("/forgot_password")
    public ResponseEntity<?> processForgotPassword(@RequestBody PasswordResetRequest passwordResetRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.processForgotPassword(passwordResetRequest));
    }

    @GetMapping("/reset_password")
    public void getResetPassword(@RequestParam("token") String token, HttpServletResponse response) {
        try {
            userService.processResetPassword(token);
            response.sendRedirect(frontendUrl + "/reset-password");
        } catch (UserNotFoundException ex) {
            log.error(ex.getMessage());
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @PostMapping("/reset_password")
    public ResponseEntity<?> processResetPassword(@RequestBody PasswordUpdateRequest passwordUpdateRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.updatePassword(passwordUpdateRequest));
    }
}
