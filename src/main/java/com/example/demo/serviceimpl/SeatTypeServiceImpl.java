package com.example.demo.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.SeatType;
import com.example.demo.repository.SeatTypeRepository;
import com.example.demo.serviceinf.SeatTypeServiceInf;

@Service
public class SeatTypeServiceImpl implements SeatTypeServiceInf{
	
	@Autowired
	SeatTypeRepository seatTypeRepository;

	@Override
	public boolean addSeatType(SeatType seatType) {
		
		if(seatTypeRepository.existsById(seatType.getSeatTypeId())) {
			return false;
		}
		seatTypeRepository.save(seatType);
		return true;
	}

}
