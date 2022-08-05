package com.softmelon.sofy.service;

import com.softmelon.sofy.dto.UserInformationDTO;
import com.softmelon.sofy.exceptions.UserNotFoundException;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.User;
import com.softmelon.sofy.model.UserInformation;
import com.softmelon.sofy.repository.UserInformationRepository;
import com.softmelon.sofy.repository.UserRepository;
import com.softmelon.sofy.request.UserInformationUpdateRequest;
import com.softmelon.sofy.response.UserInformationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.softmelon.sofy.service.UserService.USER_NOT_FOUND_MESSAGE;

@Service
public class UserInformationService extends PublicService<UserInformation, UserInformationDTO> {

    @Autowired
    private UserInformationRepository userInformationRepository;

    @Autowired
    private UserRepository userRepository;

    public UserInformationResponse getUserInformation(Long userId) {
        UserInformationDTO user = super.read(userId);
        return new UserInformationResponse(user);
    }

    public String updateUserInformation(Long userId, UserInformationUpdateRequest updateRequest) {

        User user = userRepository.findById(userId).orElseThrow(
                () -> new UserNotFoundException(String.format(USER_NOT_FOUND_MESSAGE, "id", userId)));

        var userInformation = user.getUserInformation();

        userInformation.setGender(updateRequest.getGender());
        userInformation.setDatOfBirth(updateRequest.getDateOfBirth());
        userInformation.setContact(updateRequest.getContact());
        userInformation.setCity(updateRequest.getCity());
        userInformation.setAddress(updateRequest.getAddress());
        userInformation.setPostCode(updateRequest.getPostCode());

        var updatedUserInformation = userInformationRepository.save(userInformation);
        user.setUserInformation(updatedUserInformation);

        userRepository.save(user);
        return "Update successful";
    }
}
