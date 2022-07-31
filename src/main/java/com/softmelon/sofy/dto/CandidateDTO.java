package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.AuditModel;
import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class CandidateDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String Name;

	private String Surname;

	private String code;

	private String note;

	private Date date;
	
	private InteractionsDTO interaction;
}
