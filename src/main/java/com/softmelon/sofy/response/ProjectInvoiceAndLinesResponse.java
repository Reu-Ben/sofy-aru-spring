package com.softmelon.sofy.response;

import java.util.List;
import java.util.stream.Collectors;

import com.softmelon.sofy.dto.InvoiceDTO;
import com.softmelon.sofy.dto.InvoiceLinesDTO;

import lombok.Data;

@Data
public class ProjectInvoiceAndLinesResponse {

	private Long invoiceId;

	private String projectName;

	private Long projectId;

	private List<InvociceLineDetails> lines;

	public ProjectInvoiceAndLinesResponse(InvoiceDTO invoice, List<InvoiceLinesDTO> lines) {

		if (invoice != null) {
			invoiceId = invoice.getId();

			projectName = invoice.getProject().getName();

			projectId = invoice.getProject().getId();
		}
		if (lines != null) {
			this.lines = lines.stream().map(line -> new InvociceLineDetails(line)).collect(Collectors.toList());
		}

	}

}
