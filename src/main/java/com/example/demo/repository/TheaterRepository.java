package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Theater;


public interface TheaterRepository extends JpaRepository<Theater, Integer> {
	
	List<Theater> findByTheaterLocation(String theaterLocation);

}
