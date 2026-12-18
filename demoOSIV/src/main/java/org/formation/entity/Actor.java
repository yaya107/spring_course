package org.formation.entity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Actor implements Serializable{
	private static final long serialVersionUID = 2097287084741490964L;
	@Id
	@GeneratedValue
	private Long id;
	private String name;
	
	
	
 	@JsonBackReference
	@ManyToMany(mappedBy = "actors")
	private Set<Movie> movies = new HashSet<>();
	
	
	public Actor() {
	}

	public Actor(String name) {
		this.name = name;
	}

	// update from inverse end
	public void addMovie(Movie movie) {
		movies.add(movie);
		movie.getActors().add(this);
	}
	
	public void removeMovie(Movie movie) {
		movies.remove(movie);
		movie.getActors().remove(this);
	}
	
	
	
	
	
	public Set<Movie> getMovies() {
		return movies;
	}

	public void setMovies(Set<Movie> movies) {
		this.movies = movies;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@Override
	public String toString() {
		return "Actor [id=" + id + ", name=" + name + "]";
	}

}
