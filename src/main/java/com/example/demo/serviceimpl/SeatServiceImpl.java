package com.example.demo.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Screen;
import com.example.demo.model.Seat;
import com.example.demo.model.SeatType;
import com.example.demo.repository.ScreenRepository;
import com.example.demo.repository.SeatRepository;
import com.example.demo.repository.SeatTypeRepository;
import com.example.demo.serviceinf.SeatServiceInf;

@Service
public class SeatServiceImpl implements SeatServiceInf{
	
	@Autowired
	SeatTypeRepository seatTypeRepository;
	
	@Autowired
	ScreenRepository screenRepository;
	
	@Autowired
	SeatRepository seatRepository;

	@Override
	public boolean assignSeatTypes(int screenId) {
		Optional<Screen> optionalScreen = screenRepository.findById(screenId);
	    SeatType recliner = seatTypeRepository.findById(1).orElse(null);
	    SeatType sofa = seatTypeRepository.findById(2).orElse(null);
	    SeatType chair = seatTypeRepository.findById(3).orElse(null);
	    if(optionalScreen.isPresent()) {
	    	
	    	Screen screen = optionalScreen.get();
	    	for (Seat seat : screen.getSeats()) {
		        String seatNumber = seat.getSeatNumber();

		        if (seatNumber.startsWith("A")) {
		            seat.setSeatType(recliner);
		        } else if (seatNumber.startsWith("B")) {
		            seat.setSeatType(sofa);
		        } else if (seatNumber.startsWith("C") || seatNumber.startsWith("D")) {
		            seat.setSeatType(chair);
		        }

		         // Save the updated seat with the correct SeatType
		        seatRepository.save(seat);
		        
		    }
	    	return true;
	    }
		return false;
	}

}
