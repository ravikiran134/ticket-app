package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

import com.example.demo.dto.MovieDetailsDTO;
import com.example.demo.model.Movie;
import com.example.demo.serviceimpl.MovieServiceImpl;
import com.example.demo.serviceinf.MovieServiceInf;

@RestController
public class MovieController {
	
	@Autowired
	MovieServiceInf movieServiceInf;
	
	
	@PostMapping(value = "/addMovie")
	public boolean addMovie(@RequestBody Movie movie ) {
		System.out.println(movie.getMovieId());
		return movieServiceInf.addMovie(movie);
	}
	
	@GetMapping(value = "/getMovies/{location}")
	public List<MovieDetailsDTO> getMoviesByLocation(@PathVariable String location){
		return movieServiceInf.getMovieByLocation(location);
		
	}

}
