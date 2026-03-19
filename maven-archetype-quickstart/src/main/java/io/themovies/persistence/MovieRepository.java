package io.themovies.persistence;

import java.util.List;

import io.themovies.model.Movie;

public interface MovieRepository {
    List<Movie> findAll();
    void save(Movie movie);
    void delete(Long id);
}