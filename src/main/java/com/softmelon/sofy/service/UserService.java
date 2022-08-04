package com.softmelon.sofy.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.exceptions.UserNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.mapper.UserMapper;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.repository.UserRepository;
import com.softmelon.sofy.request.PasswordResetRequest;
import com.softmelon.sofy.request.PasswordUpdateRequest;
import com.softmelon.sofy.response.ListOfUsersResponse;
import com.softmelon.sofy.response.UserInformationResponse;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService extends PublicService<User, UserDTO> {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private UserMapper userMapper;

	@Autowired
	private EmailService emailService;

	public UserDTO findByEmail(String email) {
		Optional<User> user = userRepository.findByEmail(email);
		if (user.isEmpty()) {
			throw new UsernameNotFoundException("The specified email dosent exist");
		}
		return userMapper.toDTO(user.get());
	}

	public String processForgotPassword(PasswordResetRequest passwordResetRequest) {
		String token = UUID.randomUUID().toString();

		var foundUser = userRepository.findByEmail(passwordResetRequest.getEmail())
				.orElseThrow(() -> new UserNotFoundException("The specified email doesnt exist"));

		foundUser.setResetPasswordToken(token);
		userRepository.save(foundUser);

		var link = "http://localhost:8080/reset_password?token=" + token;

		emailService.send(foundUser.getEmail(), buildMail(foundUser.getName(), link),
				"Here's the link to reset your password");
		log.info("New password token: {}", token);
		return token;
	}

	public String processResetPassword(String token) {
		this.getUserByResetToken(token);

		return "Reset Password Form";
	}

	private String buildMail(String name, String link) {
		return "<p>Hello, " + name + "</p>" + "<p>You have requested to reset your password.</p>"
				+ "<p>Click the link below to change your password:</p>" + "<p><a href=\"" + link
				+ "\">Change my password</a></p>" + "<br>" + "<p>Ignore this email if you do remember your password, "
				+ "or you have not made the request.</p>";
	}

	public String updatePassword(PasswordUpdateRequest passwordUpdateRequest) {
		var userByResetToken = this.getUserByResetToken(passwordUpdateRequest.getToken());
		var encodedPassword = passwordEncoder.encode(passwordUpdateRequest.getPassword());
		userByResetToken.setPassword(encodedPassword);
		return "Password Update Successful";
	}

	private User getUserByResetToken(String token) {
		return userRepository.findByResetPasswordToken(token)
				.orElseThrow(() -> new UserNotFoundException("No user with requested token"));
	}

	public List<ListOfUsersResponse> getAllUsers() {
		return super.findAll().stream().map(user -> new ListOfUsersResponse(user)).collect(Collectors.toList());
	}

	public void deleteUser(Long id) {
		UserDTO user = super.read(id);
		user.setActive(false);
		super.update(user);
	}

	public UserInformationResponse getUserInformation(Long userId) {
		UserDTO user = super.read(userId);
		return new UserInformationResponse(user.getUserInformation());
	}
}
