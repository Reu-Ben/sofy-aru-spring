package com.softmelon.sofy.scheduler;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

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

	private String toSend;

	@Scheduled(cron = "*/3 * * * * *")
	public void cronJobSch() throws ParseException {
		toSend = "";
		String mailTo = birthDaySettingsService.read(1L).getMailTo();
		List<String> mail = new ArrayList<>();

		if (mailTo == null) {
			throw new ResourceNotFoundException("THE MAIL IS WRONG");
		}

		for (PersonDTO person : personService.getAllAproachingBirthdays()) {
			System.out.println("FOUND  " + person.getName());

			String composition = person.getName() + " " + person.getSurname() + " Date : " + person.getDateOfBirth()
					+ "\n " + "Address :" + person.getGiftAddress() + " Phone :" + person.getPrivatePhoneNumber();
			mail.add(composition);
		}
		if (!mail.isEmpty()) {
			mail.forEach(person -> {
				toSend += person;
			});
	
			mailServiceV2.sendEMailWithAuthentication(mailTo, toSend, "Birthday Alert");
		}

	}

}
