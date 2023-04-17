package com.softmelon.sofy.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
public class EmailFailureException extends RuntimeException {

	public EmailFailureException(String msg) {
		super(msg);
	}
}
