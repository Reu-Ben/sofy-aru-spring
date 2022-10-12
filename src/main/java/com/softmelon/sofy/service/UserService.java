package com.softmelon.sofy.service;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;

import com.softmelon.sofy.dto.HourlyRateDTO;
import com.softmelon.sofy.dto.RoleDTO;
import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.exceptions.EmailInvalid;
import com.softmelon.sofy.exceptions.PagableException;
import com.softmelon.sofy.exceptions.PasswordMisMatchException;
import com.softmelon.sofy.exceptions.UserExistsException;
import com.softmelon.sofy.exceptions.UserNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.repository.ProjectRepository;
import com.softmelon.sofy.repository.UserRepository;
import com.softmelon.sofy.request.CreateUserRequest;
import com.softmelon.sofy.request.PasswordResetRequest;
import com.softmelon.sofy.request.PasswordUpdateRequest;
import com.softmelon.sofy.request.UpdateAvatarRequest;
import com.softmelon.sofy.request.UpdateUserPassword;
import com.softmelon.sofy.request.UpdateUserRequest;
import com.softmelon.sofy.response.CustomResponseBuilder;
import com.softmelon.sofy.response.ListOfUsersResponse;
import com.softmelon.sofy.response.ProjectManageresResponse;
import com.softmelon.sofy.response.UserResponse;
import com.softmelon.sofy.security.utils.RandomPasswordGenerator;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService extends PublicService<User, UserDTO> {

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private RoleService roleService;

	@Autowired
	private RandomPasswordGenerator passwordGenerator;

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private HourlyCostService hourlyRateService;

	@Autowired
	private EmailService emailService;

	@Autowired // CORRECT MAIL SEVICE
	private MailServiceV2 mailService;

	@Value("${app.baseUrl}")
	private String baseUrl;

	public static final String USER_NOT_FOUND_MESSAGE = "No user with %s: %s found";

	public UserDTO findByEmail(String email) {
		Optional<User> user = ((UserRepository) repository).findByEmail(email);
		if (user.isEmpty()) {
			throw new UsernameNotFoundException(String.format(USER_NOT_FOUND_MESSAGE, "email", email));
		}
		return super.mapper.toDTO(user.get());
	}

	@org.springframework.transaction.annotation.Transactional(propagation = Propagation.REQUIRED)
	public void create(CreateUserRequest createUserRequest) {

		if (((UserRepository) repository).findByEmail(createUserRequest.getEmail()).isEmpty()) {
			if (!mailService.isValidEmailAddress(createUserRequest.getEmail())) {
				throw new EmailInvalid("The specified Email is Invalid");
			}
			Set<RoleDTO> auth = new HashSet<>();
			UserDTO user = new UserDTO();
			String randomPassword = passwordGenerator.getPassword(6);
			user.setName(createUserRequest.getName());
			user.setSurname(createUserRequest.getSurname());
			user.setEmail(createUserRequest.getEmail());
			createUserRequest.getRoleId().forEach(id -> {
				auth.add(roleService.read(id));
			});
			user.setContact(createUserRequest.getContact());
			user.setInitials(createUserRequest.getInitials());
			user.setAuthority(auth);
			user.setPassword(passwordEncoder.encode(randomPassword));
			user.setIsAccountNonExpired(true);
			user.setIsAccountNonLocked(true);
			user.setIsActive(true);
			user.setIsCredentialsNonExpired(true);
			UserDTO created = super.create(user);
			HourlyRateDTO rate = new HourlyRateDTO();
			rate.setHourCost(createUserRequest.getHourlyRateRequest().getHourCost());
			rate.setHourTarriff(createUserRequest.getHourlyRateRequest().getHourTarriff());
			rate.setValidFrom(createUserRequest.getHourlyRateRequest().getValidFrom());
			rate.setUser(created);
			hourlyRateService.create(rate);

			mailService.sendEMailWithAuthentication(created.getEmail(),
					this.buildDefaultPasswordMail(created.getSurname(), randomPassword, createUserRequest.getMessage()),
					"Password Communication");

		} else {
			throw new UserExistsException();
		}
	}

	@org.springframework.transaction.annotation.Transactional(propagation = Propagation.REQUIRED)
	public void updateUser(UpdateUserRequest createUserRequest, Long id) {
		UserDTO user = super.read(id);

		if (!mailService.isValidEmailAddress(createUserRequest.getEmail())) {
			throw new EmailInvalid("The specified Email is Invalid");
		}
		user.setName(createUserRequest.getName());
		user.setSurname(createUserRequest.getSurname());
		user.setEmail(createUserRequest.getEmail());
		user.setInitials(createUserRequest.getInitials());
		super.update(user);
		HourlyRateDTO rate = hourlyRateService.findByUserId(id);
		rate.setHourCost(createUserRequest.getHourlyRateRequest().getHourCost());
		rate.setHourTarriff(createUserRequest.getHourlyRateRequest().getHourTarriff());
		rate.setValidFrom(createUserRequest.getHourlyRateRequest().getValidFrom());
		hourlyRateService.update(rate);
		mailService.sendEMailWithAuthentication(user.getEmail(),
				"Hello " + user.getName() + ", Update has been done correctly", "Update Communication");
	}

	@org.springframework.transaction.annotation.Transactional(propagation = Propagation.REQUIRED)
	public void updateUserPassword(UpdateUserPassword updateUserPasswordRequest, Long id) {
		UserDTO user = super.read(id);
		if (passwordEncoder.matches(updateUserPasswordRequest.getOldPassword(),user.getPassword())
				&& updateUserPasswordRequest.getPassword1().equals(updateUserPasswordRequest.getPassword2())) {
			user.setPassword(passwordEncoder.encode(updateUserPasswordRequest.getPassword2()));
			user.setEmail(updateUserPasswordRequest.getMail());
			super.update(user);
		} else
			throw new PasswordMisMatchException(
					"the old password does not coincide with the one entered or the two passwords do not match");
	}

	private Integer getUsersProjects(Long userId) {
		return projectRepository.findAllByProjectManagerId(userId).stream()
				.filter(project -> project.getIsActive().equals(true)).collect(Collectors.toList()).size();
	}

	public Map<Object, Object> processForgotPassword(PasswordResetRequest passwordResetRequest) {
		String token = UUID.randomUUID().toString();

		var foundUser = ((UserRepository) repository).findByEmail(passwordResetRequest.getEmail())
				.orElseThrow(() -> new UserNotFoundException(
						String.format(USER_NOT_FOUND_MESSAGE, "email", passwordResetRequest.getEmail())));

		foundUser.setResetPasswordToken(token);
		repository.save(foundUser);

		var link = baseUrl + "/reset_password?token=" + token;

		emailService.send(foundUser.getEmail(), buildMail(foundUser.getName(), link),
				"Here's the link to reset your password");
		log.info("New password token: {}", token);
		return CustomResponseBuilder.build("reset_password_token", token);
	}

	public void processResetPassword(String token) {
		this.getUserByResetToken(token);
	}

	public Map<Object, Object> updatePassword(PasswordUpdateRequest passwordUpdateRequest) {
		var userByResetToken = this.getUserByResetToken(passwordUpdateRequest.getToken());
		var encodedPassword = passwordEncoder.encode(passwordUpdateRequest.getPassword());
		userByResetToken.setPassword(encodedPassword);
		return CustomResponseBuilder.build("message", "password update successful");
	}

	private User getUserByResetToken(String token) {
		return ((UserRepository) repository).findByResetPasswordToken(token)
				.orElseThrow(() -> new UserNotFoundException(String.format(USER_NOT_FOUND_MESSAGE, "email", token)));
	}

	public List<ListOfUsersResponse> getAllUsers(int pageNo, int pageSize) throws PagableException {
		validatePageNumber(pageNo, pageSize);
		Pageable paging = PageRequest.of(pageNo - 1, pageSize);
		return repository.findAll(paging).map(user -> mapper.toDTO(user))
				.map(user -> new ListOfUsersResponse(user, getUsersProjects(user.getId()))).toList();
	}

	private void validatePageNumber(int pageNumber, int pageSize) throws PagableException {
		if (pageNumber <= 0)
			throw new PagableException(" zero-based page index, must not be negative.");

		if (pageSize <= 0)
			throw new PagableException("the size of the page to be returned, must be greater than 0");
	}

	public List<ListOfUsersResponse> search(String query, Pageable pageable) {
		if (query != null) {
			return ((UserRepository) repository).findUserQuery(query, pageable).map(user -> mapper.toDTO(user))
					.map(ListOfUsersResponse::new).toList();
		}

		return repository.findAll().stream().map(user -> mapper.toDTO(user)).map(ListOfUsersResponse::new)
				.collect(Collectors.toList());
	}

	public void updateAvatar(Long userId, UpdateAvatarRequest updateAvatarRequest) {
		UserDTO user = super.read(userId);
		super.update(user);
	}

	public void deleteAvatar(Long userId) {
		UserDTO user = super.read(userId);
		super.update(user);
	}

	public void deleteUser(Long id) {
		UserDTO user = super.read(id);
		user.setIsActive(false);
		super.update(user);
	}

	private String buildMail(String name, String link) {
		return "<p>Hello, " + name + "</p>" + "<p>You have requested to reset your password.</p>"
				+ "<p>Click the link below to change your password:</p>" + "<p><a href=\"" + link
				+ "\">Change my password</a></p>" + "<br>" + "<p>Ignore this email if you do remember your password, "
				+ "or you have not made the request.</p>";
	}

	private String buildDefaultPasswordMail(String name, String temporalPassword, String message) {
		return "Hello, " + name + " Here is your temporal password: " + temporalPassword
				+ " Please update your password after login. " + message;
	}

	public List<ProjectManageresResponse> getProjectManagers() {
		return super.findAll().stream().map(user -> new ProjectManageresResponse(user)).collect(Collectors.toList());
	}

	public UserResponse userRead(Long id) {
		return new UserResponse(super.read(id), hourlyRateService.findByUserId(id));
	}
}