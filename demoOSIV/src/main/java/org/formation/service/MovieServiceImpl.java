package org.formation.service;

import java.util.Optional;

import org.formation.entity.Movie;
import org.formation.repository.MovieRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class MovieServiceImpl implements MovieService {

	private MovieRepository repository;

	public MovieServiceImpl(MovieRepository repository) {
		this.repository = repository;
	}

	@Override
	public Optional<Movie> getMovieWithActors(Long id) {

		return repository.findById(id);
	}
	


}
