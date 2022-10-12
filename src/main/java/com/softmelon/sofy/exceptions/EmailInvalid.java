package com.softmelon.sofy.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class EmailInvalid extends RuntimeException {

	public EmailInvalid(String msg) {
		super(msg);
	}
}
