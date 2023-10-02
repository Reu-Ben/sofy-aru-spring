package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.InvoiceLinesDTO;

import lombok.Data;

@Data
public class ProjectInvoiceAndLinesResponse {

	private Long invoiceId;

	private Boolean isPaid;

	private String projectName;

	private Long projectId;

	private List<InvociceLineDetails> lines;

	private Float totalInvoiced;

	private Float totalInvoicedWithIva;

	private Float discount;

	public ProjectInvoiceAndLinesResponse(InvoiceDTO invoice, List<InvoiceLinesDTO> lines) {

		if (invoice != null) {
			invoiceId = invoice.getId();
			isPaid = invoice.getIsPaid();
			projectName = invoice.getProject().getName();

			projectId = invoice.getProject().getId();
		}
		if (lines != null) {
			totalInvoiced = invoice.getTotalInvoiced();

			if (invoice.getIva7_percent()) {
				if (totalInvoiced != null) {
					totalInvoicedWithIva = totalInvoiced + ((float) ((totalInvoiced) * 7.7) / 100);
				}
			} else {
				totalInvoicedWithIva = totalInvoiced;
			}
			this.lines = lines.stream().map(line -> new InvociceLineDetails(line)).collect(Collectors.toList());
		}

		discount = invoice.getDiscount();
	}

}
