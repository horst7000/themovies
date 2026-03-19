package io.themovies.persistence;

import java.util.List;

import io.themovies.model.Movie;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class SqlMovieRepository implements MovieRepository {
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("MoviePU");

    public void saveMovie(String title, String genre) {
        if (title.isEmpty()) return;
        
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        
        Movie m = new Movie(title, genre);
        
        em.persist(m);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Movie> findAll() {
        EntityManager em = emf.createEntityManager();
        List<Movie> movies = em.createQuery("SELECT m FROM Movie m", Movie.class).getResultList();
        em.close();
        System.out.println("Repo found "+movies.size()+" movies.");
        return movies;
    }

    @Override
    public void save(Movie movie) {
        saveMovie(movie.getTitle(), movie.getGenre());
    }

    @Override
    public void delete(Long id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'delete'");
    }
}
