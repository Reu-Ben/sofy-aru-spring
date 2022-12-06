package com.softmelon.sofy.model;

import java.util.Date;

import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;

@Data
public class Invoice extends AuditModel {

	private Long id;

	@ManyToOne
	private Project project;

	@OneToOne
	private DocumentType docType;

	private Date documentDate;

	private Date expiryDate;

	private Date paymentDate;

	private String notes;

	private Boolean iva7_percent;

	private String clientReferee;

	private String intermediateClient;

}
