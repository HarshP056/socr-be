package com.smartdocs.rest.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartdocs.service.TestService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jcifs.CIFSException;
import lombok.RequiredArgsConstructor;

@Tag(name = "test2")
@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping(value = "/test2")
@RequiredArgsConstructor
public class Test2Controller {

	@Autowired
	private TestService testService;

	@GetMapping("/getInputFiles")
	public String getInputFiles() {
		return testService.getInputFiles();
	}
	@GetMapping("/getInputFiles1")
	public String getInputFiles1() {
		return testService.getInputFiles1();
	}
	@GetMapping("/getInputFiles2")
	public String getInputFiles2() throws CIFSException {
		return testService.getInputFiles2();
	}
	@GetMapping("/getInputFiles21")
	public String getInputFiles21() throws CIFSException {
		return testService.getInputFiles21();
	}
	@GetMapping("/getInputFiles22")
	public String getInputFiles22() throws CIFSException {
		return testService.getInputFiles22();
	}
	@GetMapping("/getInputFiles3")
	public String getInputFiles3() {
		return testService.getInputFiles3();
	}
	@GetMapping("/getInputFiles31")
	public String getInputFiles31() {
		return testService.getInputFiles31();
	}
	@GetMapping("/getInputFiles4")
	public String getInputFiles4() {
		return testService.getInputFiles4();
	}

	@GetMapping("/getInputFiles5")
	public String getInputFiles5() {
		return testService.getInputFiles5();
	}

}
