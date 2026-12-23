package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Screening;
import com.example.demo.serviceinf.ScreeningServiceInf;


@RestController
public class ScreeningController {
	
	@Autowired
	ScreeningServiceInf screeningServiceInf;
	
	@PostMapping(value = "/addScreening")
	public boolean addScreening(@RequestBody Screening screening) {
		
		return screeningServiceInf.addScreening(screening);
	}

}
