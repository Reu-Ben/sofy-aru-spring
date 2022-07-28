package com.softmelon.sofy.domain;

import java.io.Serializable;

import org.springframework.data.domain.Persistable;


public abstract class AbstractModel implements Serializable, Persistable<Long> {

	private static final long serialVersionUID = 1L;

	@Override
	public boolean isNew() {
		return getId() == null;

	}

}
