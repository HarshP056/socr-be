package com.smartdocs.rest.controllers;

import org.quartz.SchedulerException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.dto.model.SpringJobDto;
import com.smartdocs.dto.response.JsonResponse;
import com.smartdocs.log.model.SpringJobLog;
import com.smartdocs.model.SpringJobDetail;
import com.smartdocs.rest.service.SpringJobService;

import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "spring-job")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/springJob")
public class SpringJobController {

	@Autowired
	private SpringJobService springJobService;
	
	@PostMapping("/schedule")
	public JsonResponse scheduleJob(@RequestBody SpringJobDto springJobDto) throws SchedulerException {
		try {
			return springJobService.scheduling(springJobDto);
		} catch (IllegalArgumentException e) {
			return new JsonResponse(JsonResponse.RESULT_FAILED, "Invalid cron expression",JsonResponse.STATUS_500);
		}
	}
	
	@GetMapping("/jobs")
	public Page<SpringJobDetail> getJobs(
			@RequestParam String orderBy, 
			@RequestParam int page, @RequestParam int size){
		return springJobService.getAll(page-1, size, orderBy);
	}
	
	@GetMapping("/logs/{jobName}")
	public Page<SpringJobLog> getLogs(@PathVariable String jobName,
			@RequestParam String orderBy, 
			@RequestParam int page, @RequestParam int size){
		return springJobService.getLogs(jobName, page-1, size, orderBy);
	}
}
