package org.formation.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQuery;

@Entity

public class Movie {
	@Id
	@GeneratedValue
	private Long id;
	private String name;

	@JsonManagedReference
	@ManyToMany(cascade = CascadeType.PERSIST)
	@JoinTable(
			name = "movie_actor",
			joinColumns = {@JoinColumn(name="movie_id")},
			inverseJoinColumns = {@JoinColumn(name="actor_id")}
		)
	private Set<Actor> actors = new HashSet<>();
	
	

	public Movie() {
	}
	
	public Movie(String name) {
		this.name = name;
	}
	
	

	public Set<Actor> getActors() {
		return actors;
	}

	public void setActors(Set<Actor> actors) {
		this.actors = actors;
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
		return "Movie [id=" + id + ", name=" + name +  "]";
	}

}
