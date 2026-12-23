package com.example.demo.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
public class SeatType {

	@Id
    private int seatTypeId;
    private String seatTypeName;
    private double price;

    @JsonManagedReference // This side will be serialized
    @JsonIgnore
    @OneToMany(mappedBy = "seatType", cascade = CascadeType.ALL)
    private List<Seat> seats;
	
}
