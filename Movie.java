

public class Movie {

    private int id;
    private String movieName;
    private String director;
    private String genre;
    private double rating;

    public Movie() {
    }

    public Movie(int id, String movieName, String director, String genre, double rating) {
        this.id = id;
        this.movieName = movieName;
        this.director = director;
        this.genre = genre;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
