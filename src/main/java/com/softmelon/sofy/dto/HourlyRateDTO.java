package com.softmelon.sofy.dto;

import java.util.Date;

import com.softmelon.sofy.domain.dto.AuditDTO;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class HourlyRateDTO extends AuditDTO {

	private static final long serialVersionUID = 1L;

	private Long id;

	private String hourTarriff;

	private String hourCost;

	private Date validFrom;

	private UserDTO user;

}
