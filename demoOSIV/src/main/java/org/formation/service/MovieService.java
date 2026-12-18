package org.formation.service;

import java.util.Optional;

import org.formation.entity.Movie;

public interface MovieService {
	Optional<Movie> getMovieWithActors(Long id);
}
