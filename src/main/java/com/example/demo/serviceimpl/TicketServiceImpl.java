package com.example.demo.serviceimpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Screening;
import com.example.demo.model.Seat;
import com.example.demo.model.Ticket;
import com.example.demo.model.User;
import com.example.demo.repository.ScreeningRepository;
import com.example.demo.repository.SeatRepository;
import com.example.demo.repository.TicketRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.serviceinf.TicketServiceInf;

@Service
public class TicketServiceImpl implements TicketServiceInf{
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	ScreeningRepository screeningRepository;
	
	@Autowired
	SeatRepository seatRepository;
	
	@Autowired
	TicketRepository ticketRepository;

	@Override
	public boolean bookTicket(Ticket ticket) {
		
		Optional<User> optionalUser = userRepository.findById(ticket.getUser().getUserId());
		Optional<Screening> optionalScreening = screeningRepository.findById(ticket.getScreening().getScreeningId());
		
		
		if(optionalUser.isPresent() && optionalScreening.isPresent()) {
			
			 // Find the seats from the database
	        List<Seat> seats = new ArrayList<>();
	        for (Seat seat : ticket.getSeats()) {
	            Optional<Seat> optionalSeat = seatRepository.findById(seat.getSeatId());
	            if (!optionalSeat.isPresent()) {
	                System.out.println("Seat with ID " + seat.getSeatId() + " not found");
	                return false;
	            }
	            seats.add(optionalSeat.get());
	        }
	        ticket.setShowDate(optionalScreening.get().getShowTime());
	        ticket.setUser(optionalUser.get());
	        ticket.setScreening(optionalScreening.get());
	        ticket.setSeats(seats);
	        
	        ticketRepository.save(ticket);
	        return true;
		}
		return false;
	}

}
