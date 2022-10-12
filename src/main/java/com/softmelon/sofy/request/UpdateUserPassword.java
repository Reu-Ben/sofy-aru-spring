package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class UpdateUserPassword {

	private String mail;

	private String newPassword;

	private String repeatNewPassword;

	private String oldPassword;

}
