package com.softmelon.sofy.domain.dto;

import java.util.Date;

public abstract class AuditDTO extends AbstractDTO {

	private static final long serialVersionUID = 1L;

	protected Date createdOn;

	protected String owner;

	protected Date lastModifiedOn;

	protected String lastModifiedBy;

}
