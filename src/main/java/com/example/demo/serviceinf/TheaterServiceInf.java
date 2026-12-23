package com.example.demo.serviceinf;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Theater;

public interface TheaterServiceInf {

	public boolean addTheater(Theater theater);
	
	public boolean addMovieToTheater(int theaterId, int movieId);
	
	public Theater updateTheater(Theater theater);
	
	public List<Theater> getTheaterByName(String theaterName);
	
	public List<Theater> getAllTheaters();
	
	public List<Theater> getTheaterByLocation(String theaterLocation);
	
}
