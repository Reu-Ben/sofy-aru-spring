package com.softmelon.sofy.response;

import lombok.Data;

@Data
public class FileDetails {

	private String path;

	public FileDetails(String path) {
		this.path = path;
	}

}
