package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.persistence.ManyToMany;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;




@Data
@Entity
@NoArgsConstructor
public class Seat {
	
	@Id
    private int seatId;
    private String seatNumber;
    
    @JsonIgnore // Avoid serializing this field
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "screenId", nullable = false)
    private Screen screen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seatTypeId", nullable = false)
    private SeatType seatType;

    @ManyToMany(mappedBy = "seats")
    private List<Ticket> tickets;

}
