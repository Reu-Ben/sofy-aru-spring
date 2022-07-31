package com.softmelon.sofy.mapper;

import org.mapstruct.Mapper;

import com.softmelon.sofy.dto.RoleDTO;
import com.softmelon.sofy.model.Role;

@Mapper(componentModel = "spring")
public interface RoleMapper extends IMapper<Role, RoleDTO>{

}
