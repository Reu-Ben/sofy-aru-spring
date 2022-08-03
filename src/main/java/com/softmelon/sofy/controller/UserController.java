package com.softmelon.sofy.controller;



import com.softmelon.sofy.dto.CandidateDTO;
import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.model.Candidate;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.request.PasswordResetRequest;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.CandidateService;
import lombok.extern.slf4j.Slf4j;
import net.bytebuddy.utility.RandomString;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.UserService;

import javax.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/api/v1/users")
@Slf4j
public class UserController extends AbstractController<UserDTO, User, UserService> {
}
