package com.softmelon.sofy.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.mapper.UserMapper;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.repository.UserRepository;

@Service
public class UserService extends PublicService<User, UserDTO> {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserMapper userMapper;

	public UserDTO findByEmail(String email) {
		Optional<User> user = userRepository.findByEmail(email);
		if (!user.isPresent()) {
			throw new UsernameNotFoundException("The specified email dosent exist");
		}
		return userMapper.toDTO(user.get());
	}
}
