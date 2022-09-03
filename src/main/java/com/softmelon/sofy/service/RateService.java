package com.softmelon.sofy.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.response.RatesResponse;
import com.softmelon.sofy.staticEnum.ProjectChargeTypeEnum;

@Service
public class RateService {

	public List<RatesResponse> getRates() {
		return Stream.of(ProjectChargeTypeEnum.values()).map(e -> new RatesResponse(e.toString()))
				.collect(Collectors.toList());
	}
}
