package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Screen;
import com.example.demo.serviceinf.ScreenServiceInf;

@RestController
public class ScreenController {
	
	@Autowired
	ScreenServiceInf screenServiceInf;
	
	@PostMapping(value="/addScreen")
	public boolean addScreen(@RequestBody Screen screen) {
		
		return screenServiceInf.addScreen(screen);
	}

}
