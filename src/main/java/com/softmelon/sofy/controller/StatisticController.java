package com.softmelon.sofy.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.softmelon.sofy.service.StatisticsService;

@RestController
@RequestMapping("/api/v1/statistic")
@CrossOrigin("*")
public class StatisticController {
	
	@Autowired
	private StatisticsService statisticsService;
	
	
	@GetMapping("/read")
	public ResponseEntity<?> findStatistic(){
		return ResponseEntity.ok(statisticsService.getStatistics());
	}

}
