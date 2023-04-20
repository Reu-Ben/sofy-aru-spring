package com.softmelon.sofy.security.utils;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.softmelon.sofy.invoice.IData;
import com.softmelon.sofy.invoice.LocalHostConfiguration;
import com.softmelon.sofy.invoice.ServerDataConfiguration;

@Component
public class WordFactory {

	@Value("${deployServer}")
	private Boolean isServer;

	public IData makeIData() {

		if (isServer) {
			System.out.println("DEPLOYING FOR SERVER");
			return new ServerDataConfiguration();
		} else {
			System.out.println("DEPLOYING FOR LOCALHOST");
			return new LocalHostConfiguration();
		}
	}
}
