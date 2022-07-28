package com.softmelon.sofy.service;

import org.springframework.stereotype.Service;
import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.User;

@Service
public class UserService extends PublicService<User,UserDTO> {

}
