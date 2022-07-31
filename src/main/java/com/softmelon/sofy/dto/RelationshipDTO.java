package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class RelationshipDTO extends AuditDTO{

	private static final long serialVersionUID = 1L;

	private Long id;

	private String name;

	private String surname;

	private String phone;

	private String email;

	private String title;

	private Date startDate;

	private Date endDate;

	private CompanyDTO company;
}
