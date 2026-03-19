package io.themovies;

import io.themovies.model.Movie;
import io.themovies.persistence.MovieRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MovieController {
    private final MovieRepository repository;
    private final ObservableList<Movie> observableMovies = FXCollections.observableArrayList();

    public MovieController(MovieRepository repository) {
        this.repository = repository;
        load();
    }

    public final void load() {
        observableMovies.setAll(repository.findAll());
    }

    public ObservableList<Movie> getObservableMovies() {
        return observableMovies;
    }

    public void addMovie(String title, String genre) {
        Movie m = new Movie(title, genre);
        repository.save(m);
        load();
    }
}
