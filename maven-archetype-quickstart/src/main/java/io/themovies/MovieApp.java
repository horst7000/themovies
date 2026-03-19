package io.themovies;

import io.themovies.persistence.SqlMovieRepository;
import io.themovies.ui.MainWindow;
import javafx.application.Application;

public class MovieApp {

    public static void main(String[] args) {
        SqlMovieRepository movieRepository = new SqlMovieRepository();
        MovieController movieController = new MovieController(movieRepository);
        // System.out.println("Anzahl Filme im Controller: " + movieController
        //     .getObservableMovies().size());

        MainWindow.setMovieController(movieController);
        Application.launch(MainWindow.class, args);
    }

}