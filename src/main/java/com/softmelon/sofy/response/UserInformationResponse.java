package com.softmelon.sofy.response;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.UserInformationDTO;

import lombok.Data;

@Data
public class UserInformationResponse {

	private String mobile;

	private String postCode;

	private Date dateOfBirth;

	private String city;

	private String address;

	private String gender;

	private List<LanguagesResponse> languages;

	public UserInformationResponse(UserInformationDTO userInfo) {

		mobile = userInfo.getContact();
		postCode = userInfo.getPostCode();
		dateOfBirth = userInfo.getDateOfBirth();
		city = userInfo.getCity();
		address = userInfo.getAddress();
		userInfo.getGender();
		gender = userInfo.getGender().toString();
		languages = userInfo.getLanguages().stream().map(language -> new LanguagesResponse(language))
				.collect(Collectors.toList());
	}

}
