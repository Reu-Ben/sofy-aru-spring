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

	public static String swissRound(float number) {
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

	public static String swissDate(Date date) {
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd.MM.yyyy");

		// Format the date as a string
		return dateFormat.format(date);
	}
}
