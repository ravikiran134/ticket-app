package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Ticket;
import com.example.demo.repository.TicketRepository;
import com.example.demo.serviceinf.TicketServiceInf;

@RestController
public class TicketController {
	
	@Autowired
	TicketServiceInf ticketServiceInf;
	
	@PostMapping(value = "/bookTicket")
	public boolean bookTicket(@RequestBody Ticket ticket) {
		
		return ticketServiceInf.bookTicket(ticket);
		
	}

}
