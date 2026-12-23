package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Screen;

@Repository
public interface ScreenRepository extends JpaRepository<Screen, Integer>{

}
