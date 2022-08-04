package com.softmelon.sofy.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.UserInformationDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.UserInformation;

@Service
public class UserInformationService extends PublicService<UserInformation, UserInformationDTO>{

		
	public List<UserInformation> getUser(){
		return super.repository.findAll();
	}
}
