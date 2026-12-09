package th.ac.cdti.rottenpotatoes.domain;

/** Represents a moviegoer using the application. */
public record Moviegoer(String name, String email) {
  /** Validates the moviegoer fields before creation. */
  public Moviegoer {
    if (name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (!email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}
