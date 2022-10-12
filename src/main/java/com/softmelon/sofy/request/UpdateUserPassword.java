package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class UpdateUserPassword {
	
	private String mail;
	
	private String password1;
	
	private String password2;
	
	private String oldPassword;

}
