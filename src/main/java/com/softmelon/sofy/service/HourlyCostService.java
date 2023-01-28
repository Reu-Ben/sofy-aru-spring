package com.softmelon.sofy.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.HourlyRateDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.HourlyRate;
import com.softmelon.sofy.repository.HourlyRateRepository;

@Service
public class HourlyCostService extends PublicService<HourlyRate, HourlyRateDTO> {

	public HourlyRateDTO findByUserId(Long userId) {

		Optional<HourlyRate> rate = ((HourlyRateRepository) repository).findByUserId(userId);

		if (rate.isPresent()) {
			return super.mapper.toDTO(rate.get());
		} else {
			return null;
		}
	}
}
