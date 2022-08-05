package com.softmelon.sofy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.UserDTO;
import com.softmelon.sofy.dto.UserInformationDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.UserInformation;
import com.softmelon.sofy.repository.UserInformationRepository;
import com.softmelon.sofy.request.UserInformationUpdateRequest;
import com.softmelon.sofy.response.UserInformationResponse;

@Service
public class UserInformationService extends PublicService<UserInformation, UserInformationDTO> {

	@Autowired
	private UserInformationRepository userInformationRepository;

	@Autowired
	private UserService userService;

	public UserInformationResponse getUserInformation(Long userId) {

		UserInformation user = userInformationRepository.findByUserId(userId);
		System.out.println("\n \n \n " + user.toString());

		return new UserInformationResponse(null);
	}

	public UserInformationDTO updateUserInformation(Long userId, UserInformationUpdateRequest updateRequest) {

		UserDTO user = userService.read(userId);

		UserInformationDTO userInformation = user.getUserInformation();
		userInformation.setAddress(updateRequest.getAddress());
		userInformation.setDateOfBirth(updateRequest.getDateOfBirth());
		userInformation.setCity(updateRequest.getCity());
		userInformation.setPostCode(updateRequest.getPostCode());
		userInformation.setGender(updateRequest.getGender());

		return super.update(userInformation);
	}
}
