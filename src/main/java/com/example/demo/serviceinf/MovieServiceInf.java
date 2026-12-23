package com.example.demo.serviceinf;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.MovieDetailsDTO;
import com.example.demo.model.Movie;


public interface MovieServiceInf {
	
	public boolean addMovie(Movie movie);
	
	public List<Movie> getMovieByName(String movieName);
	
	public List<Movie> getAllMovies();
	
	public boolean removeMovie(int movieId);
	
	public List<MovieDetailsDTO> getMovieByLocation(String location);

}
