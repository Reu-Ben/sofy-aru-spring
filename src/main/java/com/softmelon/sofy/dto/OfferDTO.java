package com.softmelon.sofy.dto;

import java.util.Date;
import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class OfferDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private Date date;

	private String description;

	private String businessLine;

	private List<DocumentDTO> documents;
}
