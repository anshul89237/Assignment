package com.lpu.demo.controller;

import org.slf4j.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/process")
public class ProcessingController {
	
	private static final Logger Logger = org.slf4j.LoggerFactory.getLogger(ProcessingController.class);
	
	@GetMapping
	public String hii()
	{
		Logger.info("hii method called");
		return "hiii";
	}
}
