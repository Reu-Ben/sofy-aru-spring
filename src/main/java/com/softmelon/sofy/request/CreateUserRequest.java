package com.softmelon.sofy.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class CreateUserRequest {
    String name;

    String surname;

    String email;

    String avatar;

    String contact;

    Long countryId;

    Long roleId;
}
