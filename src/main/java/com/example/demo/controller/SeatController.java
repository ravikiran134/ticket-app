package com.example.demo.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Screen;
import com.example.demo.model.Seat;
import com.example.demo.model.SeatType;
import com.example.demo.repository.ScreenRepository;
import com.example.demo.repository.SeatRepository;
import com.example.demo.repository.SeatTypeRepository;
import com.example.demo.serviceinf.SeatServiceInf;

import jakarta.websocket.server.PathParam;

@RestController
public class SeatController {
	
	@Autowired
	SeatServiceInf seatServiceInf;
	
	
	
	@PostMapping(value = "/assignSeatTypes/{screenId}")
	public boolean assignSeatTypes(@PathVariable int screenId) {
		
	    return seatServiceInf.assignSeatTypes(screenId);
	}

	
}
