package com.softmelon.sofy.dto;

import java.util.List;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class InvoiceLinesDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private InvoiceDTO invoice;

	private String info;

	private Float cost;

	private List<ProjectTimeLineDTO> timeLine;
}
