


import java.util.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/movies")
public class MovieController {

    List<Movie> movies = new ArrayList<>();

    public MovieController() {
        movies.add(new Movie(1, "RRR", "Rajamouli", "Action", 9.0));
        movies.add(new Movie(2, "Titanic", "James Cameron", "Romance", 8.5));
        movies.add(new Movie(3, "Inception", "Christopher Nolan", "Sci-Fi", 9.2));
    }

    // 1. GET - Display all movies
    @GetMapping
    public List<Movie> getAllMovies() {
        return movies;
    }

    // 2. GET - Search movie by ID
    @GetMapping("/{id}")
    public Movie getMovieById(@PathVariable int id) {

        return movies.stream()
                .filter(m -> m.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // 3. GET - Search movies by genre
    @GetMapping("/search")
    public List<Movie> searchByGenre(@RequestParam String genre) {

        return movies.stream()
                .filter(m -> m.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

    // 4. POST - Add new movie
    @PostMapping
    public String addMovie(@RequestBody Movie movie) {

        movies.add(movie);
        return "Movie added successfully";
    }

    // 5. PUT - Update movie details
    @PutMapping("/{id}")
    public String updateMovie(@PathVariable int id,
                              @RequestBody Movie newMovie) {

        for (Movie m : movies) {

            if (m.getId() == id) {

                m.setMovieName(newMovie.getMovieName());
                m.setDirector(newMovie.getDirector());
                m.setGenre(newMovie.getGenre());
                m.setRating(newMovie.getRating());

                return "Movie updated successfully";
            }
        }

        return "Movie not found";
    }

    // 6. DELETE - Delete movie
    @DeleteMapping("/{id}")
    public String deleteMovie(@PathVariable int id) {

        boolean removed = movies.removeIf(m -> m.getId() == id);

        if (removed) {
            return "Movie deleted successfully";
        }

        return "Movie not found";
    }
}
