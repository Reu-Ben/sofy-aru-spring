package com.softmelon.sofy.security.utils;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ResourceLoader;
import org.springframework.stereotype.Component;

import com.softmelon.sofy.dto.UserDTO;

@Component
public class HtmlCreationUtils {

	@Autowired
	private ResourceLoader resourceLoader;

	@Value("${sofyUrl}")
	private String sofyUrl;

	private String getUserCreatedHtmlPage() throws IOException {
		InputStream stream = resourceLoader.getResource("classpath:templates/userCreated.txt").getInputStream();
		return converDataOfInputStreamToString(stream);
	}

	private String getOTPMailer() throws IOException {
		InputStream stream = resourceLoader.getResource("classpath:templates/UserOTP.txt").getInputStream();
		return converDataOfInputStreamToString(stream);
	}

	private String converDataOfInputStreamToString(InputStream stream) throws IOException {
		String outPut = "";

		DataInputStream dataInputStr = new DataInputStream(stream);

		int count = stream.available();
		// Create byte array
		byte[] b = new byte[count];
		// Read data into byte array
		int bytes = dataInputStr.read(b);
		for (byte by : b) {
			// Print the character
			outPut += (char) by;
		}
		return outPut;
	}

	public String parseHtmlWithUserDetails(UserDTO user, String password, String message) throws IOException {
		return getUserCreatedHtmlPage().replaceAll("!!first_name!!", user.getName() + " " + user.getSurname())
				.replaceAll("!!sofy_url!!", this.sofyUrl).replaceAll("..password..", password)
				.replaceAll("!!message!!", message).replaceAll("!!mail!!", user.getEmail());
	}

	public String sendOTP(UserDTO user, String password, String message) throws IOException {
		return getOTPMailer().replaceAll("!!first_name!!", user.getName() + " " + user.getSurname())
				.replaceAll("!!sofy_url!!", this.sofyUrl).replaceAll("..password..", password)
				.replaceAll("!!message!!", message).replaceAll("!!mail!!", user.getEmail());
	}

}