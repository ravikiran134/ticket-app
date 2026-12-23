package com.example.demo.serviceimpl;

import java.util.List;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;
import java.util.stream.Collectors;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.MovieDetailsDTO;
import com.example.demo.dto.ScreeningDTO;
import com.example.demo.model.Movie;
import com.example.demo.repository.MovieRepository;
import com.example.demo.serviceinf.MovieServiceInf;


@Service
public class MovieServiceImpl implements MovieServiceInf {
	
	@Autowired
	MovieRepository movieRepository;
	
	@PersistenceContext
	private EntityManager entityManager;

	@Override
	public boolean addMovie(Movie movie) {
		
		List<Movie> movies = (List<Movie>) movieRepository.findAll();
		
		for(Movie movieL : movies) {
			
			if(movieL.getMovieId() == movie.getMovieId()) {
				System.out.println(movieL.getMovieId() + "" + movie.getMovieId() );
				return false;
			}
			
		}
		movieRepository.save(movie);
		return true;
		
	}

	@Override
	public List<Movie> getMovieByName(String movieName) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Movie> getAllMovies() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean removeMovie(int movieId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<MovieDetailsDTO> getMovieByLocation(String location) {
	    List<Movie> movies = entityManager.createQuery(
	        "SELECT DISTINCT m FROM Movie m " +
	        "JOIN FETCH m.screenings sc " +
	        "JOIN FETCH sc.screen s " +
	        "JOIN FETCH s.theater t " +
	        "WHERE t.theaterLocation = :location", Movie.class)
	        .setParameter("location", location)
	        .getResultList();

	    return movies.stream().map(movie -> {
	        MovieDetailsDTO dto = new MovieDetailsDTO();
	        dto.setMovieName(movie.getMovieName());
	        
	        List<ScreeningDTO> screeningDTOs = movie.getScreenings().stream().map(screening -> {
	            ScreeningDTO screeningDTO = new ScreeningDTO();
	            screeningDTO.setScreenName(screening.getScreen().getScreenNumber());
	            screeningDTO.setTheaterName(screening.getScreen().getTheater().getTheaterName());
	            screeningDTO.setTheaterLocation(screening.getScreen().getTheater().getTheaterLocation());
	            return screeningDTO;
	        }).collect(Collectors.toList());

	        dto.setScreenings(screeningDTOs);
	        return dto;
	    }).collect(Collectors.toList());
	}


}
