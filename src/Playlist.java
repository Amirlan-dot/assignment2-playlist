/**
 * A playlist keeps songs in a fixed order inside an array.
 * The same Song object can be in several playlists at once (aggregation):
 * a song lives on its own and is not deleted together with the playlist.
 */
public class Playlist {
    private final String name;
    private final Song[] songs;
    private int count;

    public Playlist(String name, int capacity) {
        this.name = (name == null || name.isBlank()) ? "New playlist" : name;
        if (capacity < 1) {
            capacity = 1;
        } else if (capacity > 100) {
            capacity = 100;
        }
        this.songs = new Song[capacity];
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    public int getCapacity() {
        return songs.length;
    }

    /** Adds a song at the end. Null, a full playlist or the same object already inside -> false. */
    public boolean add(Song s) {
        if (s == null || count == songs.length) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (songs[i] == s) {
                return false;
            }
        }
        songs[count] = s;
        count++;
        return true;
    }

    /** The song at this index, or null when the index is outside 0 to count - 1. */
    public Song get(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        return songs[index];
    }

    /** Takes the song out and moves the next songs one cell left, so there are no gaps. */
    public Song remove(int index) {
        if (index < 0 || index >= count) {
            return null;
        }
        Song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        songs[count - 1] = null;
        count--;
        return removed;
    }

    /** Swaps the song with the one before it. Index outside 1 to count - 1 -> false. */
    public boolean moveUp(int index) {
        if (index < 1 || index >= count) {
            return false;
        }
        Song temp = songs[index - 1];
        songs[index - 1] = songs[index];
        songs[index] = temp;
        return true;
    }

    public void playAll() {
        for (int i = 0; i < count; i++) {
            songs[i].play();
        }
    }

    public int totalSeconds() {
        int sum = 0;
        for (int i = 0; i < count; i++) {
            sum += songs[i].getSeconds();
        }
        return sum;
    }

    /** The song with the most plays, the first one on a tie, null when the playlist is empty. */
    public Song mostPlayed() {
        if (count == 0) {
            return null;
        }
        Song best = songs[0];
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > best.getPlays()) {
                best = songs[i];
            }
        }
        return best;
    }

    /** A new array of length count with the same song objects. Changing it does not change the playlist. */
    public Song[] getSongs() {
        Song[] copy = new Song[count];
        for (int i = 0; i < count; i++) {
            copy[i] = songs[i];
        }
        return copy;
    }

    @Override
    public String toString() {
        int total = totalSeconds();
        return name + ": " + count + "/" + songs.length + " songs, total "
                + String.format("%d:%02d", total / 60, total % 60);
    }

    public void printReport() {
        System.out.println(toString());
        for (int i = 0; i < count; i++) {
            System.out.println("  " + (i + 1) + ". " + songs[i]);
        }
    }
}
