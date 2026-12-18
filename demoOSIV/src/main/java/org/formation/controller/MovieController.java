package org.formation.controller;

import java.util.Optional;

import org.formation.entity.Movie;
import org.formation.service.MovieService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class MovieController {

	private final MovieService service;

	public MovieController(MovieService service) {
		this.service = service;
	}
	
	
	// Open Session in View
	@GetMapping("movies/{id}")
	Optional<Movie> getMovie(@PathVariable Long id){
		return service.getMovieWithActors(id);
	}
	
	
}
