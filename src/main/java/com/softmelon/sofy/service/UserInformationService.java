package com.softmelon.sofy.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.UserInformationDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.UserInformation;
import com.softmelon.sofy.repository.UserInformationRepository;
import com.softmelon.sofy.request.UserInformationUpdateRequest;

@Service
public class UserInformationService extends PublicService<UserInformation, UserInformationDTO> {

	@Autowired
	private UserInformationRepository userInformationRepository;

	public UserInformationDTO getUserInformation(Long userId) {

		Optional<UserInformation> user = userInformationRepository.findByUserId(userId);
		if (user.isPresent())
			return super.mapper.toDTO(user.get());
		else
			throw new ResourceNotFoundException("The specified id isn't present in the database");
	}

	public UserInformationDTO updateUserInformation(Long userId, UserInformationUpdateRequest updateRequest) {

		UserInformationDTO userInformation = this.getUserInformation(userId);
		userInformation.setAddress(updateRequest.getAddress());
		userInformation.setDateOfBirth(updateRequest.getDateOfBirth());
		userInformation.setCity(updateRequest.getCity());
		userInformation.setPostCode(updateRequest.getPostCode());
		userInformation.setGender(updateRequest.getGender());
		return super.update(userInformation);
	}
}
