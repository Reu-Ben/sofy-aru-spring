package com.softmelon.sofy.scheduler;

import java.text.ParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.exceptions.ResourceNotFoundException;
import com.softmelon.sofy.service.BirthdaySettingsService;
import com.softmelon.sofy.service.MailServiceV2;
import com.softmelon.sofy.service.PersonService;

@Component
public class Schedule {

	// EVeryday from 8 - 10 am
	// 0 0 8-10 * * *

	@Autowired
	private PersonService personService;

	@Autowired
	private BirthdaySettingsService birthDaySettingsService;

	@Autowired
	private MailServiceV2 mailServiceV2;

	@Scheduled(cron = "*/3 * * * * *")
	public void cronJobSch() throws ParseException {

		String mailTo = birthDaySettingsService.read(1L).getMailTo();

		if (mailTo == null) {
			throw new ResourceNotFoundException("THE MAIL IS WRONG");
		}

		for (PersonDTO person : personService.getAllAproachingBirthdays()) {

			String composition = "Hello, " + person.getName() + " " + person.getSurname()
					+ "Is celebrating birthday on : " + person.getDateOfBirth();

			//mailServiceV2.sendEMailWithAuthentication(mailTo, composition, "Birthday Alert");
		}

	}

}
