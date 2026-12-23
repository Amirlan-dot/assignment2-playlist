/**
 * An artist never changes after it is created: all fields are final and there are no setters.
 */
public class Artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public Artist(String name, String genre, int debutYear) {
        this.name = (name == null || name.isBlank()) ? "Unknown artist" : name;
        this.genre = (genre == null || genre.isBlank()) ? "other" : genre;
        this.debutYear = (debutYear >= 1900 && debutYear <= 2026) ? debutYear : 0;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public int getDebutYear() {
        return debutYear;
    }

    /** True when the debut year is known and the given year is not before it. */
    public boolean isActiveIn(int year) {
        return debutYear != 0 && year >= debutYear;
    }

    @Override
    public String toString() {
        if (debutYear == 0) {
            return name + " (" + genre + ")";
        }
        return name + " (" + genre + ", since " + debutYear + ")";
    }
}
