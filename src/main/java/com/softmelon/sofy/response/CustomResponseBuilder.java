package com.softmelon.sofy.response;

import java.util.HashMap;
import java.util.Map;

import lombok.Data;

/**
 * 
 * @author Reuben Mensah
 * 
 *         This Class allows us to create custom response with the builder
 *         method
 *
 */

@Data
public class CustomResponseBuilder {

	private static Map<Object, Object> response = new HashMap<>();

	/**
	 * Call this method the static way to provide a custom response
	 * 
	 */
	public static Map<Object, Object> build(Object key, Object value) {
		response.put(key, value);
		return response;
	}
}
