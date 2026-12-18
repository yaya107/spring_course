package org.formation.service;

import java.util.Optional;

import org.formation.DemoOsivApplication;
import org.formation.entity.Actor;
import org.formation.entity.Movie;
import org.formation.repository.ActorRepository;
import org.formation.repository.MovieRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SimpleService {


	private ActorRepository actorRepository;
	private MovieRepository movieRepository;

	public SimpleService(ActorRepository actorRepository, MovieRepository movieRepository) {
		this.actorRepository = actorRepository;
		this.movieRepository = movieRepository;

	}

	
	public void create() {
		Movie movie = new Movie("Movie8");
		
		Actor actor = new Actor("Actor8");
		Actor actor2 = new Actor("Actor88");
		
		actor.addMovie(movie);
		actor2.addMovie(movie);
		
		movieRepository.save(movie);	
		
	}
	


	public void fetch() {
		Optional<Movie> movieOptional = movieRepository.findById(1L);

		movieOptional.ifPresent(movie -> System.out.println(movie.getActors()) );


	}
	
}
