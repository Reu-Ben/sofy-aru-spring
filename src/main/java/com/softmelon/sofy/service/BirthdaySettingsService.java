package com.softmelon.sofy.service;

import org.springframework.stereotype.Service;

import com.softmelon.sofy.dto.BirthdaySettingsDTO;
import com.softmelon.sofy.generics.service.PublicService;
import com.softmelon.sofy.model.BirthdaySettings;
import com.softmelon.sofy.request.BirthdaySettingsRequest;
import com.softmelon.sofy.response.BirthdaySettingsResponse;

@Service
public class BirthdaySettingsService extends PublicService<BirthdaySettings, BirthdaySettingsDTO> {

	public void updateSettings(BirthdaySettingsRequest req) {
		BirthdaySettingsDTO dto = super.read(req.getId());
		dto.setMailTo(req.getMailTo());
		dto.setDays(req.getDays());
		super.create(dto);
	}

	public BirthdaySettingsResponse getSettings() {
		return new BirthdaySettingsResponse(super.read(1L));
	}

}
