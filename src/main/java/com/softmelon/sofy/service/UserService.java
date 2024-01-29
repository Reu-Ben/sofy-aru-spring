package com.softmelon.sofy.service;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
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
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.exceptions.UserExistsException;
import com.softmelon.sofy.exceptions.UserNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.mapper.ProjectMapper;
import com.softmelon.sofy.model.Project;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.repository.ProjectRepository;
import com.softmelon.sofy.repository.UserRepository;
import com.softmelon.sofy.request.CreateUserRequest;
import com.softmelon.sofy.request.PasswordResetRequest;
import com.softmelon.sofy.request.UpdateUserPassword;
import com.softmelon.sofy.request.UpdateUserRequest;
import com.softmelon.sofy.response.ListOfProjectsResponse;
import com.softmelon.sofy.response.ListOfUsersResponse;
import com.softmelon.sofy.response.ProjectManageresResponse;
import com.softmelon.sofy.response.UserDetailsResponseV2;
import com.softmelon.sofy.response.UserResponse;
import com.softmelon.sofy.security.utils.HtmlCreationUtils;
import com.softmelon.sofy.security.utils.RandomPasswordGenerator;
import com.softmelon.sofy.security.utils.UserImages;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService extends PublicService<User, UserDTO> {

	private UserImages userProfiles;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private RoleService roleService;

	@Autowired
	private RandomPasswordGenerator passwordGenerator;

	@Autowired
	private ProjectRepository projectRepository;

	@Autowired
	private ProjectMapper projectMapper;

	@Autowired
	private HourlyCostService hourlyRateService;

	@Autowired // CORRECT MAIL SEVICE
	private MailServiceV2 mailService;

	@Autowired
	private HtmlCreationUtils htmlCreationUtils;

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
	public void create(CreateUserRequest createUserRequest) throws IOException {

		this.userProfiles = UserImages.getInstance();

		if (((UserRepository) repository).findByEmail(createUserRequest.getEmail()).isEmpty()) {
			if (!mailService.isValidEmailAddress(createUserRequest.getEmail())) {
				throw new EmailInvalid("La mail specificata non è corretta");
			}

			if (createUserRequest.getHourlyRateRequest().getHourCost() == null
					|| createUserRequest.getHourlyRateRequest().getHourCost().isBlank()) {
				throw new ResourceNotFoundException("Specificare Il costo orario Collaboratore");
			}

			if (createUserRequest.getName() == null || createUserRequest.getName().isBlank()
					|| createUserRequest.getHourlyRateRequest().getHourCost().isBlank()) {
				throw new ResourceNotFoundException("Specificare Il nome  del Collaboratore");
			}

			if (createUserRequest.getSurname() == null || createUserRequest.getSurname().isBlank()
					|| createUserRequest.getHourlyRateRequest().getHourCost().isBlank()) {
				throw new ResourceNotFoundException("Specificare Il cognome del Collaboratore");
			}

			if (createUserRequest.getHourlyRateRequest().getHourTarriff() == null
					|| createUserRequest.getHourlyRateRequest().getHourTarriff().isBlank()) {
				throw new ResourceNotFoundException("Specificare Il tariffa oraria Collaboratore");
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
			user.setAvatar(userProfiles.getRandomImage());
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
					this.htmlCreationUtils.parseHtmlWithUserDetails(user, randomPassword,
							createUserRequest.getMessage()),

					"Password Communication");

		} else {
			throw new UserExistsException();
		}
	}

	@org.springframework.transaction.annotation.Transactional(propagation = Propagation.REQUIRED)
	public void updateUser(UpdateUserRequest createUserRequest, Long id) {

		UserDTO user = super.read(id);
		HourlyRateDTO rate = null;
		boolean isRateUpdatable = true;

		if (!mailService.isValidEmailAddress(createUserRequest.getEmail())) {
			throw new EmailInvalid("The specified Email is Invalid");
		}

		user.setName(createUserRequest.getName());
		user.setSurname(createUserRequest.getSurname());
		user.setEmail(createUserRequest.getEmail());
		user.setInitials(createUserRequest.getInitials());
		super.update(user);

		rate = hourlyRateService.findByUserId(user.getId());
		if (rate == null) {
			rate = new HourlyRateDTO();
			isRateUpdatable = false;
		}

		rate.setHourCost(createUserRequest.getHourlyRateRequest().getHourCost());
		rate.setHourTarriff(createUserRequest.getHourlyRateRequest().getHourTarriff());
		rate.setValidFrom(createUserRequest.getHourlyRateRequest().getValidFrom());
		rate.setUser(user);
		if (isRateUpdatable) {
			hourlyRateService.update(rate);
		} else {
			hourlyRateService.create(rate);
		}

		mailService.sendEMailWithAuthentication(user.getEmail(),
				"Hello " + user.getName() + ", Update has been done correctly", "Update Communication");
	}

	@org.springframework.transaction.annotation.Transactional(propagation = Propagation.REQUIRED)
	public void updateUserPassword(UpdateUserPassword updateUserPasswordRequest, Long id) {
		UserDTO user = super.read(id);
		if (passwordEncoder.matches(updateUserPasswordRequest.getOldPassword(), user.getPassword())) {
			if (!updateUserPasswordRequest.getRepeatNewPassword().equals(updateUserPasswordRequest.getNewPassword())) {
				throw new PasswordMisMatchException("THE NEW PASSWORD DOES NOT MATCH THE REPEAT NEW PASSWORD");
			}
			user.setPassword(passwordEncoder.encode(updateUserPasswordRequest.getNewPassword()));
			user.setEmail(updateUserPasswordRequest.getMail());
			super.update(user);
		} else
			throw new PasswordMisMatchException(
					"the old password does not coincide with the one entered or the two passwords do not match");
	}

	private Integer getUsersProjects(Long userId) {
		return projectRepository.findAllByProjectManagerId(userId).stream()
				.filter(project -> project.getIsActive().equals(true) && getProjectsOfCurrentYEar(project))
				.collect(Collectors.toList()).size();
	}

	private boolean getProjectsOfCurrentYEar(Project p) {
		Date date = new Date();
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		String year = formatter.format(date).split("/")[2];
		if (p.getStartDate() != null) {
			return p.getStartDate().toString().split("-")[0].equals(year);
		} else {
			return false;
		}
	}

	private Integer getUsersClosedProjects(Long userId) {
		return projectRepository.findAllByProjectManagerId(userId).stream()
				.filter(project -> project.getIsActive().equals(false) && getProjectsOfCurrentYEar(project))
				.collect(Collectors.toList()).size();
	}

	public void processForgotPassword(PasswordResetRequest passwordResetRequest) {

		User foundUser = ((UserRepository) repository).findByEmail(passwordResetRequest.getEmail())
				.orElseThrow(() -> new UserNotFoundException(
						String.format(USER_NOT_FOUND_MESSAGE, "email", passwordResetRequest.getEmail())));

		String password = passwordGenerator.getPassword(4);
		// foundUser.setPassword();
		foundUser.setResetPasswordToken(passwordEncoder.encode(password));
		mailService.sendEMailWithAuthentication(foundUser.getEmail(), "code : " + password, "RESET PASSWORD");
		repository.save(foundUser);
		System.out.println("\n \n \n \n OTP  _ " + password);
	}

	public List<ListOfUsersResponse> getAllUsers(int pageNo, int pageSize) throws PagableException {
		validatePageNumber(pageNo, pageSize);
		Pageable paging = PageRequest.of(pageNo - 1, pageSize);

		return repository.findAll(paging).map(user -> mapper.toDTO(user))
				.map(user -> new ListOfUsersResponse(user, getUsersProjects(user.getId()),
						getUsersClosedProjects(user.getId())))

				.toList().stream().sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname()))
				.filter(user -> user.getEmail().contains("aru-sa.com"))
				.collect(Collectors.toList());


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

	public void deleteUser(Long id) {
		UserDTO user = super.read(id);
		user.setIsActive(false);
		super.update(user);
	}

	public List<ProjectManageresResponse> getProjectManagers() {
		return super.findAll().stream().sorted((val, val1) -> val.getSurname().compareTo(val1.getSurname()))
				.filter(userdto -> userdto.getEmail().contains("aru-sa.com"))
				.map(user -> new ProjectManageresResponse(user)).collect(Collectors.toList());
	}

	public UserResponse userRead(Long id) {
		return new UserResponse(super.read(id), hourlyRateService.findByUserId(id));
	}

	/*
	 * Activate/Deactivate User by ID Reads user by id Activates/deactivates user
	 */
	public void activateUser(Long id) {
		UserDTO user = super.read(id);
		boolean checkState = user.getIsActive() ? false : true;
		user.setIsActive(checkState);
		super.update(user);
	}

	public UserDetailsResponseV2 getUsersDetails(Long userId) {
		UserDTO user = super.read(userId);
		return new UserDetailsResponseV2(user, getUserProjects(userId), this.getUsersProjects(userId));
	}

	private List<ListOfProjectsResponse> getUserProjects(Long userID) {
		return projectRepository.findAllByProjectManagerId(userID).stream()
				.map(p -> new ListOfProjectsResponse(projectMapper.toDTO(p))).collect(Collectors.toList());
	}

	public void changeUserPassword(String code, String newPassword, String email) {
		Optional<User> user = ((UserRepository) repository).findByEmail(email);

		if (user.isPresent()) {
			User foundUser = user.get();
			if (passwordEncoder.matches(code, foundUser.getResetPasswordToken())) {
				foundUser.setPassword(passwordEncoder.encode(newPassword));
				foundUser.setResetPasswordToken(null);
				super.update(super.mapper.toDTO(foundUser));
			} else {
				throw new ResourceNotFoundException("The specified CODE IS WRONG");
			}
		} else {
			throw new ResourceNotFoundException("User Is not present ");
		}
	}

	public UserDTO findByOtp(String otp) {
		Optional<User> user = ((UserRepository) repository).findByOtp(otp);
		if (user.isPresent()) {
			return super.mapper.toDTO(user.get());
		} else {
			throw new ResourceNotFoundException("OTP IS WRONG");
		}
	}
} 