package com.softmelon.sofy.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.dto.RoleDTO;
import com.softmelon.sofy.model.Role;
import com.softmelon.sofy.restful.abstraction.AbstractController;
import com.softmelon.sofy.service.RoleService;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController extends AbstractController<RoleDTO, Role, RoleService>{

}
