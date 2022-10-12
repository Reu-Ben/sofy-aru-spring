package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.HourlyRateDTO;
import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.request.CreateUserRequest;
import com.softmelon.sofy.request.HourlyRateRequest;

import lombok.Data;

@Data
public class UserResponse {

	private List<RolesResponse> roleId;

	private String email;

	private String name;

	private String surname;

	private String initials;

	private String message;

	private String contact;

	private HourlyRateResponse hourlyRateResponse;

	public UserResponse(UserDTO user, HourlyRateDTO hourlyRateDTO) {

		roleId = user.getAuthority().stream().map(role -> new RolesResponse(role)).collect(Collectors.toList());
		email = user.getEmail();
		name = user.getSurname();
		initials = user.getInitials();
		contact = user.getContact();
		if (hourlyRateDTO != null) {
			hourlyRateResponse = new HourlyRateResponse(hourlyRateDTO);
		}
	}

}
