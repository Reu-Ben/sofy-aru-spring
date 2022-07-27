package com.softmelon.sofy.domain;

import java.io.Serializable;

import org.springframework.data.domain.Persistable;

public abstract class AbstractModel implements Serializable, Persistable<Long> {

	@Override
	public boolean isNew() {
		return getId() == null;

	}

}
