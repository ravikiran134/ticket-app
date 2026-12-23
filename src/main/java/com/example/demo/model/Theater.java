package com.example.demo.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
public class Theater {
	
	@Id
	private int theaterId;
	private String theaterName;
	private String theaterLocation;
	private int totalCapacity;
	
	@JsonManagedReference // This side will be serialized
	@JsonIgnore
    @OneToMany(mappedBy = "theater", cascade = CascadeType.ALL)
    private List<Screen> screens;  

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "movie_theater",
        joinColumns = @JoinColumn(name = "theaterId"),
        inverseJoinColumns = @JoinColumn(name = "movieId")
    )
    private List<Movie> movie;
	
	
	
	
}
