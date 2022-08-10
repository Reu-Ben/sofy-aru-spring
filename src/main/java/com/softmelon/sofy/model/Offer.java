package com.softmelon.sofy.model;

import java.util.Date;
import java.util.List;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.softmelon.sofy.domain.AuditModel;

import lombok.Data;

@Entity
@Data
public class Offer extends AuditModel {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	private Date date;

	private String description;

	private String businessLine;

	@OneToMany
	private List<Document> documents;

}
