package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.RoleService;

@RestController
@RequestMapping("/api/v1/roles")
@CrossOrigin("*")
public class RoleController {

	@Autowired
	private RoleService roleService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		return ResponseEntity.status(HttpStatus.OK).body(roleService.findAllRoles());
	}
}
