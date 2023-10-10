package com.softmelon.sofy.response;

import java.util.List;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.InvoiceLinesDTO;
import com.softmelon.sofy.service.utils.GenericUtils;

import lombok.Data;

@Data
public class InvoiceCalculationResponse {

	private String type;

	private String date;

	private Float sum;

	private Boolean paid;

	public InvoiceCalculationResponse(InvoiceDTO dto, List<InvoiceLinesDTO> lines) {

		type = dto.getDocType().getType();
		if (dto.getPaymentDate() != null) {
			date = dto.getPaymentDate().toString().substring(0, 10);

		}
		sum = Float.parseFloat(GenericUtils.swissRound(sumCalculator(lines)));
		paid = dto.getIsPaid();
	}

	private Float sumCalculator(List<InvoiceLinesDTO> lines) {
		Float sum = 0F;
		for (InvoiceLinesDTO line : lines) {
			sum += line.getCost();
		}
		return sum;
	}
}
