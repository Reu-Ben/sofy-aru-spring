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

	private String discount;

	private String cost;

	private String discountType;

	private List<ProjectTimeLineDTO> timeLine;
}
