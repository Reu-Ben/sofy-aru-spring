package com.softmelon.sofy.security.service;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.exceptions.PasswordMisMatchException;
import com.softmelon.sofy.request.LoginRequest;
import com.softmelon.sofy.response.LoginResponse;
import com.softmelon.sofy.security.UserDetailsImplementatation;
import com.softmelon.sofy.security.utils.HtmlCreationUtils;
import com.softmelon.sofy.security.utils.JwtUtil;
import com.softmelon.sofy.security.utils.RandomPasswordGenerator;
import com.softmelon.sofy.service.MailServiceV2;
import com.softmelon.sofy.service.UserService;

@Service
public class UserSecurityService {

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private UserDetailsService userDetailsService;

	@Autowired
	private RandomPasswordGenerator passswordGenerator;

	@Autowired
	private UserService userService;

	@Autowired
	private HtmlCreationUtils htmlCreationUtils;

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired // CORRECT MAIL SEVICE
	private MailServiceV2 mailService;

	public Long login(LoginRequest loginRequest) throws IOException {

		try {
			authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getEmail(), loginRequest.getPassword()));
		} catch (BadCredentialsException e) {
			throw new BadCredentialsException("The specified login details are invalid!");
		}
		UserDetailsImplementatation userDetails = (UserDetailsImplementatation) userDetailsService
				.loadUserByUsername(loginRequest.getEmail());
		createOtp(loginRequest.getEmail());
		return userDetails.getId();
	}

	public void createOtp(String email) throws IOException {
		UserDTO user = userService.findByEmail(email);

		final Long expiresIn5 = System.currentTimeMillis() + TimeUnit.MINUTES.toMillis(5);
		final String otp = passswordGenerator.getRandomNumberString();
		System.out.println("OTP : " + otp);
		user.setOtp(otp);
		user.setExpiresIn(expiresIn5);
		userService.update(user);

//		mailService.sendEMailWithAuthentication(user.getEmail(),
		// this.htmlCreationUtils.parseHtmlWithUserDetails(user, otp, "Non Condividere
		// il codice con nessuno"),
		// "OTP Communication");

	}

	public void refreshOtp(Long userId) throws IOException {
		UserDTO user = userService.read(userId);
		if (user.getOtp() != null) {
			if (user.getExpiresIn() != null) {
				this.createOtp(user.getEmail());
			}
		}
	}

	public LoginResponse validateOtp(String otp, Long userId) {

		UserDTO user = userService.read(userId);

		if (user.getOtp() != null) {
			if (user.getOtp().equals(otp)) {
				if (!isOtpExpired(user.getExpiresIn())) {
					user.setOtp(null);
					user.setExpiresIn(null);
					userService.update(user);
					UserDetailsImplementatation userDetails = (UserDetailsImplementatation) userDetailsService
							.loadUserByUsername(user.getEmail());
					return new LoginResponse(jwtUtil.generateToken(userDetails));
				} else {
					throw new BadCredentialsException("OTP Scaduto!");
				}

			} else {
				throw new BadCredentialsException("OTP SBAGLIATO!");
			}
		} else {
			throw new PasswordMisMatchException("L'utente specificato non è corretto!");
		}

	}

	private boolean isOtpExpired(Long otpExpiry) {
		Long now = System.currentTimeMillis();
		return otpExpiry - now < 0 ? true : false;
	}

}