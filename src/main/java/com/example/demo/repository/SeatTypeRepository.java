package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.SeatType;

@Repository
public interface SeatTypeRepository extends JpaRepository<SeatType, Integer>{

}
