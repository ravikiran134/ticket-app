package com.example.demo.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Movie;
import com.example.demo.model.Screen;
import com.example.demo.model.Theater;
import com.example.demo.repository.MovieRepository;
import com.example.demo.repository.TheaterRepository;
import com.example.demo.serviceinf.TheaterServiceInf;

@Service
public class TheaterServiceImpl implements TheaterServiceInf {
	
	@Autowired
	TheaterRepository theaterRepo;
	
	@Autowired
	MovieRepository movieRepo;
	
	
	@Override
	public boolean addTheater(Theater theater) {
		
		if (theaterRepo.existsById(theater.getTheaterId())) {
	        return false; // Theater with the same ID already exists
	    }
		
		for(Screen screen: theater.getScreens()) {
			screen.setTheater(theater);
		}
		
		theaterRepo.save(theater);
		return true;
	}

	@Override
	public Theater updateTheater(Theater theater) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Theater> getTheaterByName(String theaterName) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Theater> getAllTheaters() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Theater> getTheaterByLocation(String theaterLocation) {
		System.out.println(theaterLocation);
		List<Theater> theatersByLocation = theaterRepo.findByTheaterLocation(theaterLocation);;
		
		return theatersByLocation;
		
		
		 
	}

	@Override
	public boolean addMovieToTheater(int movieId, int theaterId) {
		
		Theater theater = (Theater) theaterRepo.findById(theaterId).orElse(null);
		
		Movie movie = (Movie) movieRepo.findById(movieId).orElse(null);
		if(theater != null) {
			System.out.println("theater found");
			if(movie != null) {
				System.out.println("movie found");
				List<Movie> moviesInTheater = ((Theater) theater).getMovie();
				if(!moviesInTheater.contains(movie)) {
					System.out.println("movie not in theater list");
					moviesInTheater.add((Movie) movie);
					((Theater) theater).setMovie(moviesInTheater);
					theaterRepo.save(theater);
					
					return true;
				}
				
			}
			
			
			
		}
		return false;
	}

}
