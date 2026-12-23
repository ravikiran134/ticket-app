package com.example.demo.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class Screening {
	
	@Id
	private int screeningId;
	private Date showTime;
	
	@JsonBackReference // Prevent infinite recursion
    @ManyToOne
    @JoinColumn(name = "screenId")
    private Screen screen;

    @ManyToOne
    @JoinColumn(name = "movieId")
    private Movie movie;
    
    @JsonIgnore
    @OneToMany(mappedBy = "screening")
    private List<Ticket> tickets;

}
