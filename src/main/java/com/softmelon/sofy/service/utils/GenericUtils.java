package com.softmelon.sofy.service.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class GenericUtils {

	private static Float roundNumber(Float floatValue) {

		DecimalFormat df = new DecimalFormat("0.00"); // Pattern for two decimal places
		String formattedValue = df.format(floatValue);
		float roundedFloat = Float.parseFloat(formattedValue);
		return roundedFloat;
	}

	public static String swissRoundV1(float number) {
		number = roundNumber(number);
		int decimalPlaces = 2; // Default to two decimal places

		BigDecimal bd = BigDecimal.valueOf(number);
		bd = bd.setScale(decimalPlaces, RoundingMode.HALF_EVEN);

		String roundedValueString = bd.toString();

		// Append ".0" if the result has zero decimal places
		if (!roundedValueString.contains(".")) {
			roundedValueString += ".0";
		}

		return roundedValueString;
	}

	public static String swissRound(Float numero) {
		if (numero == null) {
			return "0.00";
		}
		// Convert the number to centesimi (multiply by 100)
		double numeroInCentesimi = numero * 100;

		// Calculate the remainder when divided by 5
		double resto = numeroInCentesimi % 5;

		double numeroArrotondato;

		if (resto <= 2.5) {
			// Round down to the nearest multiple of 5
			numeroArrotondato = Math.floor(numeroInCentesimi / 5) * 5;
		} else {
			// Round up to the nearest multiple of 5
			numeroArrotondato = Math.ceil(numeroInCentesimi / 5) * 5;
		}

		// Convert the result back to the original scale (divide by 100)
		numeroArrotondato /= 100;

		// Format the result to two decimal places
		Double res = Math.round(numeroArrotondato * 100.0) / 100.0;

		DecimalFormat df = new DecimalFormat("0.00"); // Pattern for two decimal places
		return df.format(res);

	}

	public static String swissDate(Date date) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");

		// Format the date as a string
		return dateFormat.format(date);
	}
}
