package com.softmelon.sofy.scheduler;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.softmelon.sofy.dto.PersonDTO;
import com.softmelon.sofy.service.BirthdaySettingsService;
import com.softmelon.sofy.service.MailServiceV2;
import com.softmelon.sofy.service.PersonService;

@Component
public class Schedule {

	@Autowired
	private PersonService personService;

	@Autowired
	private BirthdaySettingsService birthDaySettingsService;

	@Autowired
	private MailServiceV2 mailServiceV2;

	@Scheduled(cron = "0 1 1 * * *")
	public void cronJobSch() {
		String mailTo = birthDaySettingsService.read(1L).getMailTo();

		if (mailTo != null) {
			System.out.println(" Sending birthday to :" + mailTo);

			List<PersonDTO> approachingBirthdays = personService.getAllAproachingBirthdays();

			if (!approachingBirthdays.isEmpty()) {
				String htmlContent = generateHtmlList(approachingBirthdays);
				mailServiceV2.sendEMailWithAuthentication(mailTo, htmlContent, "Birthday Alert");
				mailServiceV2.sendEMailWithAuthentication("reuflams@gmail.com", htmlContent, "Birthday Alert");
			}
		}
	}

	private String generateHtmlList(List<PersonDTO> approachingBirthdays) {
		return "<ul>" + approachingBirthdays.stream().map(this::createListItem).collect(Collectors.joining()) + "</ul>";
	}

	private String createListItem(PersonDTO person) {
		return String.format(
				"<li>%s %s - Data: %s<br>Indirizzo spedizione regalo: %s<br>Indirizzo di residenza: %s<br>Telefono: %s</li>",
				person.getSurname(), person.getName(), person.getDateOfBirth(), person.getGiftAddress(),
				person.getResidenceAddress().concat(" " + person.getNpa()), person.getPrivatePhoneNumber());
	}
}