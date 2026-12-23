package com.example.demo.dto;

import java.util.List;

import lombok.Data;

@Data
public class MovieDetailsDTO {
	
	int movieId;
	String movieName;
	String director;
	String hero;
	String heroin;
	String musicDirector;
	String producer;
    private List<ScreeningDTO> screenings;

}
