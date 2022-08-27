package com.softmelon.sofy.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.softmelon.sofy.response.StatisticResponse;

@Service
public class StatisticsService {
	
	@Autowired
	private ProjectService projectService;
	
	
	public StatisticResponse getStatistics() {
		StatisticResponse statisticResponse = new StatisticResponse();
		statisticResponse.setProjects(projectService.findAll().size());
		
		return statisticResponse;
		
	}
	
	
	

}
