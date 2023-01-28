package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class ResetPasswordRequestV2 {

	private String token;

	private String email;

	private String newPassword;
}
