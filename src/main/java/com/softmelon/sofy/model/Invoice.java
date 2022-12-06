package com.softmelon.sofy.model;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;

@Data
@Entity
public class Invoice extends AuditModel {

	private Long id;

	@ManyToOne
	private Project project;

	@OneToOne
	private DocumentType docType;

	@OneToOne
	private PaymentTerms paymentTerms;

	private Date documentDate;

	private Date expiryDate;

	private Date paymentDate;

	private String object;

	private Boolean iva7_percent;

	private String clientReferee;

	private String intermediateClient;

}
