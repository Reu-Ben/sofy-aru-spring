package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class UserAvatarResponse {

	private String avatar;

	public UserAvatarResponse(String avatar) {
		this.avatar = avatar;
	}
}
