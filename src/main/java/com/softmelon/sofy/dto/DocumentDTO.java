package com.softmelon.sofy.dto;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class DocumentDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String content;

	private String type;
}
