package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.model.User;

@Mapper(componentModel = "spring")
public interface UserMapper extends IMapper<User, UserDTO>{

}
