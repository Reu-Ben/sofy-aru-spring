package com.softmelon.sofy.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;


@Data
public class PasswordResetRequest {
    private String email;
}
