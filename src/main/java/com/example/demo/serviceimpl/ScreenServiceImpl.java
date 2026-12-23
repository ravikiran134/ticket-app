package com.example.demo.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Screen;
import com.example.demo.model.Seat;
import com.example.demo.repository.ScreenRepository;
import com.example.demo.serviceinf.ScreenServiceInf;

@Service
public class ScreenServiceImpl implements ScreenServiceInf{
	
	@Autowired
	ScreenRepository screenRepository;

	@Override
	public boolean addScreen(Screen screen) {
		
		if(screenRepository.existsById(screen.getScreenId())) {
			
			Screen screenfound = screenRepository.findById(screen.getScreenId()).orElse(null);
			
			for(Seat seat:screen.getSeats()) {
				
				
				screenfound.getSeats().add(seat);
				seat.setScreen(screenfound);
				
			}
			screenRepository.save(screenfound);
			return true;
				
			
		}
		return false;
		
		
		
	}

}
