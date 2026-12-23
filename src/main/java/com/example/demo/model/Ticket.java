package com.example.demo.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class Ticket {
	
	@Id
	private int ticketId;
	
	private Date bookedDate;
	private float price;
	
	private Date showDate;
	
	@JsonBackReference // Prevent infinite recursion
    @ManyToOne
    @JoinColumn(name = "userId")
    private User user;

    @JsonBackReference // Prevent infinite recursion
    @ManyToOne
    @JoinColumn(name = "screeningId")
    private Screening screening;

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
        name = "ticket_seat",
        joinColumns = @JoinColumn(name = "ticketId"),
        inverseJoinColumns = @JoinColumn(name = "seatId")
    )
    private List<Seat> seats;


}
