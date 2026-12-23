package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.SeatType;
import com.example.demo.repository.SeatTypeRepository;
import com.example.demo.serviceinf.SeatTypeServiceInf;

@RestController
public class SeatTypeController {
	
	@Autowired
	SeatTypeServiceInf seatTypeServiceInf;
	
	@PostMapping(value = "/addSeatType")
	public boolean addSeatType(@RequestBody SeatType seatType) {
		
		return seatTypeServiceInf.addSeatType(seatType);
	}

}
