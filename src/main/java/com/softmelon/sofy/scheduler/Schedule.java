package com.softmelon.sofy.scheduler;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.softmelon.sofy.service.PersonService;

@Component
public class Schedule {
	
	// EVeryday  from 8 - 10 am 
	// 0 0 8-10 * * *

	@Autowired
	private PersonService personService;
	
	
	//@Scheduled(cron = "*/3 * * * * *")
	public void cronJobSch() throws ParseException {
		
		personService.getAllAproachingBirthdays();
		
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		Date now = new Date();
		String strDate = sdf.format(now);
		//System.out.println("Java cron job expression:: " + strDate);
	}

}
