package io.themovies;

import io.themovies.model.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        try (
            EntityManagerFactory emf = Persistence.createEntityManagerFactory("MoviePU");
            EntityManager em = emf.createEntityManager();
        ) {
            
            em.getTransaction().begin();
            
            // Neuen Film erstellen
            Movie movie = new Movie();
            movie.setTitle("Inception");
            movie.setGenre("Sci-Fi");
            movie.setReleaseYear(2010);
            
            // In DB speichern
            em.persist(movie);
            
            em.getTransaction().commit();
            
            System.out.println("Film wurde mit ID " + movie.getId() + " gespeichert!");
            
        }
    }
}
