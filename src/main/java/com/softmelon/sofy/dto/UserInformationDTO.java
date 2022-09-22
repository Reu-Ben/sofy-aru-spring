package com.softmelon.sofy.dto;

import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import com.softmelon.sofy.domain.dto.AuditDTO;
import com.softmelon.sofy.staticEnum.SexEnum;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class UserInformationDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String contact;

	private Date dateOfBirth;

	private String postCode;

	private String city;

	private String address;

	private SexEnum gender;

	private UserDTO user;

	private Set<LanguageDTO> languages = new HashSet<>();

	private String hourCost;

	private Boolean notifyBirthday;

}