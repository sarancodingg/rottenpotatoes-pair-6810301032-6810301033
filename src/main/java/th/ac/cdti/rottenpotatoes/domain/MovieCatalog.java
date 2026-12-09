package th.ac.cdti.rottenpotatoes.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/** Provides read-only access to the movie catalog. */
public final class MovieCatalog {
  private final List<Movie> movies;

  public MovieCatalog(List<Movie> movies) {
    this.movies = List.copyOf(movies);
  }

  /** Returns movies matching the specified rating. */
  public List<Movie> byRating(Rating rating) {
    return movies.stream()
        .filter(movie -> movie.rating() == rating)
        .sorted()
        .toList(); // ใช้ compareTo ของ Movie
  }

  public List<String> titlesSorted() {
    return movies.stream().sorted().map(Movie::title).toList();
  }

  /** Returns movies ordered by newest release date first. */
  public List<Movie> newestFirst(int limit) {
    return movies.stream()
        .sorted(Comparator.comparing(Movie::releaseDate).reversed())
        .limit(limit)
        .toList();
  }

  public Optional<Movie> findByTitle(String title) {
    return movies.stream().filter(movie -> movie.title().equalsIgnoreCase(title)).findFirst();
  }
}
