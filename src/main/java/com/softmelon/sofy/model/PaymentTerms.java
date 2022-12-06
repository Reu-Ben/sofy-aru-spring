package com.softmelon.sofy.model;

import javax.persistence.Entity;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;

@Entity
@Data
public class PaymentTerms extends AuditModel {

	private Long id;

	private String type;
}
//SEEDERS:
// 10, 30, Ricezzione Fattura