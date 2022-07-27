package com.softmelon.sofy.domain;

import java.util.Date;

public abstract class AuditDTO extends AbstractDTO {

	protected Date createdOn;

	protected String owner;

	protected Date lastModifiedOn;

	protected String lastModifiedBy;

}
