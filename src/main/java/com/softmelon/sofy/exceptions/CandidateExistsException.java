package com.softmelon.sofy.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class CandidateExistsException extends RuntimeException {

	public CandidateExistsException(String msg) {
		super(msg);
	}
}
