package com.softmelon.sofy.request;

import lombok.Data;


@Data
public class PasswordUpdateRequest {
    private String token;
    private String password;
}
