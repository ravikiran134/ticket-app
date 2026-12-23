package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Theater;
import com.example.demo.serviceinf.TheaterServiceInf;


@RestController
@CrossOrigin(origins = "http://localhost:4200")
public class TheaterController {
	
	@Autowired
	TheaterServiceInf theaterServiceInf;
	
	@PostMapping(value="/addTheater", consumes = "application/json")
	public boolean addTheater(@RequestBody Theater theater) {
	System.out.println("Add");
		return theaterServiceInf.addTheater(theater);
		 
	}
	
	@PostMapping(value="/{movieId}/addMovieToTheater/{theaterId}", consumes = "application/json")
	public boolean addMovieToTheater(@PathVariable int movieId, @PathVariable int theaterId) {
	System.out.println("Add");
		return theaterServiceInf.addMovieToTheater(movieId, theaterId);
		 
	}
	
	@RequestMapping(value = "/update", method=RequestMethod.PUT)
	public Theater updateTheater(Theater theater) {
		return theaterServiceInf.updateTheater(theater);
	}

	@RequestMapping(value = "/get/{theaterName}")
	public List<Theater> getTheaterByName(String theaterName) {
		
		return theaterServiceInf.getTheaterByName(theaterName);
	}

	@RequestMapping(value="/get/allTheaters", method=RequestMethod.GET)
	public List<Theater> getAllTheaters() {
		
		return theaterServiceInf.getAllTheaters();
	}

	@RequestMapping(value="/get/{theaterLocation}", method=RequestMethod.GET)
	public List<Theater> getTheaterByLocation(@PathVariable String theaterLocation) {
		
		return theaterServiceInf.getTheaterByLocation(theaterLocation);
	}

	
	

}
