package com.softmelon.sofy.security.utils;

import java.security.SecureRandom;
import java.util.Random;

import org.springframework.stereotype.Service;

@Service
public class RandomPasswordGenerator {

	private char[] SYMBOLS = "$.[]{}()?-!@#%,><:;".toCharArray();
	private char[] LOWERCASE = "abcdefghijklmnopqrstuvwxyz".toCharArray();
	private char[] UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
	private char[] NUMBERS = "0123456789".toCharArray();
	private char[] ALL_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789$*.[]{}()?!@#%&,><:;|"
			.toCharArray();
	private Random rand = new SecureRandom();

	public String getPassword(int length) {
		assert length >= 4;
		char[] password = new char[length];

		password[0] = LOWERCASE[rand.nextInt(LOWERCASE.length)];
		password[1] = UPPERCASE[rand.nextInt(UPPERCASE.length)];
		password[2] = NUMBERS[rand.nextInt(NUMBERS.length)];
		password[3] = SYMBOLS[rand.nextInt(SYMBOLS.length)];

		for (int i = 4; i < length; i++) {
			password[i] = ALL_CHARS[rand.nextInt(ALL_CHARS.length)];
		}

		for (int i = 0; i < password.length; i++) {
			int randomPosition = rand.nextInt(password.length);
			char temp = password[i];
			password[i] = password[randomPosition];
			password[randomPosition] = temp;
		}
		System.out.println("\n \n lenght" + password.length);
		return new String(password);
	}

	public String getRandomNumberString() {

		Random rnd = new Random();
		int number = rnd.nextInt(999999);
		return String.format("%06d", number);
	}

}
