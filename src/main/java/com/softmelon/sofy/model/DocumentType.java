package com.softmelon.sofy.model;

import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;

@Data
public class DocumentType extends AuditModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private String type;
}


// Seeder ,

//Fattura, Acconto, Saldo, Nota di credito