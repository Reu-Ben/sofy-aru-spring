package com.softmelon.engineering.dto;

import lombok.Data;

@Data
public class UserDTO {
	
	private Long id;

	private String email;

	private String firtName;

	private String lastName;
	
	private String password;
	
	private String avatar;
}
