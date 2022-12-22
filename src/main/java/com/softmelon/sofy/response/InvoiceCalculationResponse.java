package com.softmelon.sofy.response;

import java.util.List;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.InvoiceLinesDTO;

import lombok.Data;

@Data
public class InvoiceCalculationResponse {

	private String type;

	private String date;

	private Float sum;

	public InvoiceCalculationResponse(InvoiceDTO dto, List<InvoiceLinesDTO> lines) {
		System.out.println("INVOICE ID : " + dto.getId());

		System.out.println("LINES  : " + lines.toString());
		type = dto.getDocType().getType();
		date = dto.getPaymentDate().toString().substring(0, 10);
		sum = sumCalculator(lines);
	}

	private Float sumCalculator(List<InvoiceLinesDTO> lines) {
		Float sum = 0F;
		for (InvoiceLinesDTO line : lines) {
			sum += line.getCost();
		}
		return sum;
	}
}
