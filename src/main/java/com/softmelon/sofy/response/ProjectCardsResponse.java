package com.softmelon.sofy.response;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.List;

import com.softmelon.sofy.dto.ProjectDTO;

import lombok.Data;

@Data
public class ProjectCardsResponse {

	private Long id;

	private String projectId;

	private String ownerName;

	private String projectName;

	private String description;

	private Integer numberOfCandidates;

	private Integer thirdParties;

	private String projectManager;

	private Long projectMangerId;

	private String paymentType;

	private Boolean isActive;

	private String state;

	private String startDate;

	private String projectType;

	private String ammount;

	private String invoiceDueDate;

	private String businessLine;

	private Long businessLineId;

	private List<ProjectInvoiceAndLinesResponse> invoiceAndLines;

	private String totalInvoicedForThisInvoice;

	private String totalInvoicedWithIvaAndDiscountForThisProject;

	private String totalInvoicedWithDiscount;

	private String invoiceReferee;

	private boolean payStatus;
	
	private String clientReferee;

	private String budget;

	private String teamMembers;

	private Boolean hasInvoices;
	
	public ProjectCardsResponse(ProjectDTO project, String ownerName, Integer numberOfCandidates,
			List<ProjectInvoiceAndLinesResponse> invoiceAndLines) {
		id = project.getId();
		projectId = project.getProjectId();
		if (project.getStartDate() != null) {
			startDate = project.getStartDate().toString().substring(0, 11);
		}
		budget = project.getHoursBudget().toString() + ":" + project.getMinsBudget().toString();
		clientReferee = "";
		projectType = project.getBusinessline().getType();
		this.ownerName = ownerName;
		projectName = project.getName();
		isActive = project.getIsActive();
		// ammount = project.getRate().toString();
		ammount = project.getRate() != null ? swissRound(roundNumber((project.getRate()))) : "0.00";

		if (project.getPredictedInvoiceDate() != null) {
			invoiceDueDate = project.getPredictedInvoiceDate().toString().substring(0, 11);
		}
		invoiceReferee = project.getInvoiceReferee();
		paymentType = project.getChargeType().toString().replace("_", " ");
		state = project.getState().toString();
		projectManager = project.getProjectManager().getName() + " " + project.getProjectManager().getSurname();
		projectMangerId = project.getProjectManager().getId();
		this.numberOfCandidates = numberOfCandidates;
		businessLine = project.getBusinessline().getType();
		businessLineId = project.getBusinessline().getId();
		this.invoiceAndLines = invoiceAndLines;
		payStatus = invoiceAndLines != null && invoiceAndLines.stream().allMatch(invoice -> invoice.getIsPaid());
		hasInvoices = invoiceAndLines != null && !invoiceAndLines.isEmpty();
		this.teamMembers = project.getTeamMembers();
	}

	public ProjectCardsResponse(ProjectDTO project, String ownerName, String clinetReferee, Integer numberOfCandidates,
			List<ProjectInvoiceAndLinesResponse> invoiceAndLines) {
		id = project.getId();
		projectId = project.getProjectId();
		budget = (project.getHoursBudget() != null ? project.getHoursBudget().toString() : "0") + ":"
				+ (project.getMinsBudget() != null ? project.getMinsBudget().toString() : "00");

		this.clientReferee = clinetReferee;
		if (project.getStartDate() != null) {
			startDate = project.getStartDate().toString().substring(0, 11);
		}
		projectType = project.getBusinessline().getType();
		this.ownerName = ownerName;
		projectName = project.getName();
		isActive = project.getIsActive();
		// ammount = project.getRate().toString();
		ammount = project.getRate() != null ? swissRound(roundNumber((project.getRate()))) : "0.00";

		if (project.getPredictedInvoiceDate() != null) {
			invoiceDueDate = project.getPredictedInvoiceDate().toString().substring(0, 11);
		}
		invoiceReferee = project.getInvoiceReferee();
		paymentType = project.getChargeType().toString().replace("_", " ");
		state = project.getState().toString();
		projectManager = project.getProjectManager().getName() + " " + project.getProjectManager().getSurname();
		projectMangerId = project.getProjectManager().getId();
		this.numberOfCandidates = numberOfCandidates;
		businessLine = project.getBusinessline().getType();
		businessLineId = project.getBusinessline().getId();
		this.invoiceAndLines = invoiceAndLines;
		hasInvoices = invoiceAndLines != null && !invoiceAndLines.isEmpty();
		payStatus = invoiceAndLines != null && invoiceAndLines.stream().allMatch(invoice -> invoice.getIsPaid());
		this.teamMembers = project.getTeamMembers();
	}

	private Float calculateTotalInvoiced(List<ProjectInvoiceAndLinesResponse> invoiceAndLines) {
		Float total = 0F;

		for (ProjectInvoiceAndLinesResponse invoice : invoiceAndLines) {
			if (invoice.getTotalInvoiced() != null) {
				total += invoice.getTotalInvoiced();
			}
		}
		return total;

	}

	private Float calculateTotalInvoicedWithDiscountAndIva(List<ProjectInvoiceAndLinesResponse> invoiceLines) {
		Float tot = 0F;
		for (ProjectInvoiceAndLinesResponse lines : invoiceLines) {

			if (lines.getDiscount() != null && lines.getTotalInvoicedWithIva() != null) {
				tot += getDiscount(lines.getDiscount(), lines.getTotalInvoicedWithIva());
			}
		}
		return tot;
	}

	private Float getDiscount(Float discount, Float value) {
		return (value - (value * discount / 100));
	}

	public void setInvoiceAndLines(List<ProjectInvoiceAndLinesResponse> invoiceAndLines) {

		this.invoiceAndLines = invoiceAndLines;

		if (invoiceAndLines != null) {
			payStatus = invoiceAndLines.stream().allMatch(invoice -> invoice.getIsPaid());

			totalInvoicedForThisInvoice = swissRound(roundNumber(calculateTotalInvoiced(this.invoiceAndLines)));
			totalInvoicedWithIvaAndDiscountForThisProject = swissRound(
					roundNumber((calculateTotalInvoicedWithDiscountAndIva(this.invoiceAndLines))));
			// totalInvoicedWithDiscount = getDiscount(invoiceAndLines.get, null)
		}

	}

	private String calculateTotalInvoicedWithDiscount(List<ProjectInvoiceAndLinesResponse> invoices) {
		Float total = 0F;
		for (ProjectInvoiceAndLinesResponse invoice : invoices) {
			if (invoice.getDiscount() != null && invoice.getTotalInvoiced() != null) {
				total += getDiscount(invoice.getDiscount(), invoice.getTotalInvoiced());
			}
		}
		return swissRound(roundNumber(total));
	}

	private Float roundNumber(Float floatValue) {

		DecimalFormat df = new DecimalFormat("0.00"); // Pattern for two decimal places
		String formattedValue = df.format(floatValue);
		float roundedFloat = Float.parseFloat(formattedValue);
		return roundedFloat;
	}

	public String swissRoundV1(float number) {
		int decimalPlaces = 2; // Default to two decimal places

		BigDecimal bd = BigDecimal.valueOf(number);
		bd = bd.setScale(decimalPlaces, RoundingMode.HALF_EVEN);

		String roundedValueString = bd.toString();

		// Append ".0" if the result has zero decimal places
		if (!roundedValueString.contains(".")) {
			roundedValueString += ".0";
		}

		return roundedValueString;
	}
	
	public static String swissRound(Float numero) {
		if (numero == null) {
			return "0.00";
		}
		// Convert the number to centesimi (multiply by 100)
		double numeroInCentesimi = numero * 100;

		// Calculate the remainder when divided by 5
		double resto = numeroInCentesimi % 5;

		double numeroArrotondato;

		if (resto <= 2.5) {
			// Round down to the nearest multiple of 5
			numeroArrotondato = Math.floor(numeroInCentesimi / 5) * 5;
		} else {
			// Round up to the nearest multiple of 5
			numeroArrotondato = Math.ceil(numeroInCentesimi / 5) * 5;
		}

		// Convert the result back to the original scale (divide by 100)
		numeroArrotondato /= 100;

		// Format the result to two decimal places
		Double res = Math.round(numeroArrotondato * 100.0) / 100.0;

		DecimalFormat df = new DecimalFormat("0.00"); // Pattern for two decimal places
		return df.format(res);

	}
}
