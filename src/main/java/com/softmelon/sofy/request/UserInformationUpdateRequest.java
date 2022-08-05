package com.softmelon.sofy.request;

import com.softmelon.sofy.staticEnum.SexEnum;
import lombok.Data;

import java.util.Date;

@Data
public class UserInformationUpdateRequest {
    private String contact;

    private Date dateOfBirth;

    private String postCode;

    private String city;

    private String address;

    private SexEnum gender;

//    private List<Long> languagesIds;
}
