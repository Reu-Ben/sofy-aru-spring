package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.HourlyRateDTO;
import com.softmelon.sofy.dto.UserDTO;

import lombok.Data;

@Data
public class UserResponse {

	private List<RolesResponse> role;

	private String email;

	private String name;

	private String surname;

	private String initials;

	private String contact;

	private Long userId;

	private HourlyRateResponse hourlyRateResponse;

	public UserResponse(UserDTO user, HourlyRateDTO hourlyRateDTO) {
		surname = user.getSurname();
		role = user.getAuthority().stream().map(role -> new RolesResponse(role)).collect(Collectors.toList());
		email = user.getEmail();
		name = user.getSurname();
		initials = user.getInitials();
		contact = user.getContact();
		if (hourlyRateDTO != null) {
			hourlyRateResponse = new HourlyRateResponse(hourlyRateDTO);
		}
	}

	// Overloading the constructor for task lists
	public UserResponse(UserDTO user){
		userId = user.getId();
		surname = user.getSurname();
		name = user.getSurname();
		role = user.getAuthority().stream().map(role -> new RolesResponse(role)).collect(Collectors.toList());
		email = user.getEmail();
		initials = user.getInitials();
		contact = user.getContact();
	}

}
