package com.softmelon.sofy.controller;



import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.UserService;


@RestController
@RequestMapping("/api/v1/users")
public class UserController extends AbstractController<UserDTO, User, UserService >{
	

}
