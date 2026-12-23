/**
 * A song belongs to one artist and counts how many times it was played and liked.
 * Title, artist and length never change. Plays and likes change only through play() and like().
 */
public class Song {
    private final String title;
    private final Artist artist;
    private final int seconds;
    private int plays;
    private int likes;

    public Song(String title, Artist artist, int seconds) {
        this.title = (title == null || title.isBlank()) ? "Untitled" : title;
        this.artist = (artist == null) ? new Artist(null, null, 0) : artist;
        this.seconds = (seconds >= 1 && seconds <= 3600) ? seconds : 0;
        this.plays = 0;
        this.likes = 0;
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public int getSeconds() {
        return seconds;
    }

    public int getPlays() {
        return plays;
    }

    public int getLikes() {
        return likes;
    }

    public void play() {
        plays++;
    }

    /** At most one like per play. Returns false and changes nothing when likes already equals plays. */
    public boolean like() {
        if (likes >= plays) {
            return false;
        }
        likes++;
        return true;
    }

    /** likes / plays as a double, 0.0 when there are no plays. */
    public double likeRate() {
        if (plays == 0) {
            return 0.0;
        }
        return (double) likes / plays;
    }

    /** Minutes and seconds, for example 185 -> "3:05". Unknown length -> "-:--". */
    public String duration() {
        if (seconds == 0) {
            return "-:--";
        }
        return String.format("%d:%02d", seconds / 60, seconds % 60);
    }

    @Override
    public String toString() {
        return title + " by " + artist.getName() + " [" + duration() + "] plays: " + plays + ", likes: " + likes;
    }
}
