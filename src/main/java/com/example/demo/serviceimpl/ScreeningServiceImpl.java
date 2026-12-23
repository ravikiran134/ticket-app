package com.example.demo.serviceimpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Movie;
import com.example.demo.model.Screen;
import com.example.demo.model.Screening;
import com.example.demo.repository.MovieRepository;
import com.example.demo.repository.ScreenRepository;
import com.example.demo.repository.ScreeningRepository;
import com.example.demo.serviceinf.ScreeningServiceInf;

@Service
public class ScreeningServiceImpl implements ScreeningServiceInf{
	
	@Autowired
	ScreenRepository screenRepository;
	
	@Autowired
	MovieRepository movieRepository;
	
	@Autowired
	ScreeningRepository screeningRepository;

	@Override
	public boolean addScreening(Screening screening) {
		
		Optional<Screen> optionalScreen = screenRepository.findById(screening.getScreen().getScreenId());
		Optional<Movie> optionalMovie = movieRepository.findById(screening.getMovie().getMovieId());
		
		if(optionalScreen.isPresent() && optionalMovie.isPresent()) {
			
			screening.setScreen(optionalScreen.get());
			screening.setMovie(optionalMovie.get());
			
			screeningRepository.save(screening);
			return true;
		}
		System.out.println("Movie or Screen not found");
		return false;
	}

}
