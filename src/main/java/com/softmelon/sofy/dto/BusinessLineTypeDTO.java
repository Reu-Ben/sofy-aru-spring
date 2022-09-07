package com.softmelon.sofy.dto;

import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class BusinessLineTypeDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String type;

	private List<BusinessLineDTO> businessLine;
}
