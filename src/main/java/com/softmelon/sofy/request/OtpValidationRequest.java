package com.softmelon.sofy.request;

import lombok.Data;

@Data
public class OtpValidationRequest {

	private Long userId;

	private String otp;
}
