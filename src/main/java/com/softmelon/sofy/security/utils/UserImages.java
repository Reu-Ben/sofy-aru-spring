package com.softmelon.sofy.security.utils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class UserImages {

	private static UserImages userImages = null;

	private List<String> images = new ArrayList<>();

	private UserImages() {
		images.addAll(Arrays.asList("assets/images/User-Profiles/f1.png", "assets/images/User-Profiles/m1.png",
				"assets/images/User-Profiles/m2.png", "assets/images/User-Profiles/m3.png"));
	}

	public static UserImages getInstance() {
		if (userImages == null) {
			userImages = new UserImages();
		}
		return userImages;
	}

	public String getRandomImage() {
		return this.images.get(this.getRandomNumber(0, this.images.size() - 1));
	}

	public int getRandomNumber(int min, int max) {
		return (int) ((Math.random() * (max - min)) + min);
	}

}
