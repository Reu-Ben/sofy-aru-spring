package com.softmelon.sofy.model;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;

@Entity
@Data
public class BirthdaySettings extends AuditModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Integer days;

	private String mailTo;

}
