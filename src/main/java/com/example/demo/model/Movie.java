package com.example.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
public class Movie {
	@Id
	int movieId;
	String movieName;
	String director;
	String hero;
	String heroin;
	String musicDirector;
	String producer;
	
	@ManyToMany(mappedBy = "movie", cascade = CascadeType.ALL)
	private List<Theater> theater;
	
	
	@JsonIgnore
	@OneToMany(mappedBy = "movie", cascade = CascadeType.ALL)
	private List<Screening> screenings;
	
}
