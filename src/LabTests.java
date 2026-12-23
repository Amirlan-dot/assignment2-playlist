/**
 * Simple tests without a framework: normal, boundary and invalid cases.
 */
public class LabTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else           { failed++; System.out.println("FAIL  " + name); }
    }

    public static void main(String[] args) {
        normalCases();
        boundaryCases();
        invalidCases();
        System.out.println();
        System.out.println("passed " + passed + ", failed " + failed);
    }

    private static void normalCases() {
        System.out.println("== normal ==");

        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("artist keeps valid values",
                a.getName().equals("Aru Nova") && a.getGenre().equals("pop") && a.getDebutYear() == 2018);
        check("artist toString", a.toString().equals("Aru Nova (pop, since 2018)"));
        check("isActiveIn after debut", a.isActiveIn(2020) && !a.isActiveIn(2017));

        Song s = new Song("City Lights", a, 185);
        check("song keeps valid values and starts at 0",
                s.getTitle().equals("City Lights") && s.getArtist() == a && s.getSeconds() == 185
                        && s.getPlays() == 0 && s.getLikes() == 0);
        check("duration 185 -> 3:05", s.duration().equals("3:05"));

        s.play();
        s.play();
        check("like after play works", s.like() && s.getLikes() == 1);
        check("likeRate is a double (1 of 2 = 0.5)", s.likeRate() == 0.5);

        Playlist p = new Playlist("Morning", 5);
        Song s2 = new Song("Long Road", a, 260);
        Song s3 = new Song("Wind", a, 100);
        check("add puts songs in order", p.add(s) && p.add(s2) && p.add(s3)
                && p.getCount() == 3 && p.get(0) == s && p.get(2) == s3);
        check("totalSeconds is the sum", p.totalSeconds() == 185 + 260 + 100);

        check("moveUp swaps with the song before", p.moveUp(2) && p.get(1) == s3 && p.get(2) == s2);

        Song removed = p.remove(0);
        check("remove shifts left, no gaps", removed == s && p.getCount() == 2
                && p.get(0) == s3 && p.get(1) == s2 && p.get(2) == null);

        p.playAll();
        s2.play();
        check("mostPlayed finds the song with most plays", p.mostPlayed() == s2);

        Playlist other = new Playlist("Gym", 3);
        other.add(s2);
        other.playAll();
        check("shared song has the same plays in both playlists",
                other.get(0).getPlays() == p.get(1).getPlays() && other.get(0) == p.get(1));

        Song[] copy = p.getSongs();
        copy[0] = null;
        check("getSongs returns a copy (changing it does not change the playlist)",
                copy.length == p.getCount() && p.get(0) == s3 && copy != p.getSongs());
    }

    private static void boundaryCases() {
        System.out.println("== boundary ==");

        check("debut year 1900 and 2026 are kept",
                new Artist("x", "y", 1900).getDebutYear() == 1900
                        && new Artist("x", "y", 2026).getDebutYear() == 2026);
        check("isActiveIn the debut year itself", new Artist("x", "y", 2018).isActiveIn(2018));

        check("seconds 1 and 3600 are kept",
                new Song("t", null, 1).getSeconds() == 1 && new Song("t", null, 3600).getSeconds() == 3600);
        check("duration 60 -> 1:00 and 3600 -> 60:00",
                new Song("t", null, 60).duration().equals("1:00")
                        && new Song("t", null, 3600).duration().equals("60:00"));

        Song s = new Song("t", null, 100);
        s.play();
        check("likes can reach plays but not more", s.like() && !s.like() && s.getLikes() == 1);
        check("likeRate with no plays is 0.0", new Song("t", null, 100).likeRate() == 0.0);

        check("capacity 1 and 100 are kept",
                new Playlist("p", 1).getCapacity() == 1 && new Playlist("p", 100).getCapacity() == 100);

        Playlist one = new Playlist("p", 1);
        check("full playlist rejects a new song", one.add(s) && !one.add(new Song("u", null, 10)));

        Playlist p = new Playlist("p", 3);
        Song a = new Song("a", null, 10);
        Song b = new Song("b", null, 10);
        p.add(a);
        p.add(b);
        check("moveUp at index count - 1 works, at index 0 not", p.moveUp(1) && !p.moveUp(0));
        check("remove the last song leaves no gap", p.remove(1) == a && p.getCount() == 1 && p.get(1) == null);

        Song x = new Song("x", null, 10);
        Song y = new Song("y", null, 10);
        Playlist tie = new Playlist("tie", 3);
        tie.add(x);
        tie.add(y);
        tie.playAll();
        check("mostPlayed on a tie gives the first song", tie.mostPlayed() == x);
        check("empty playlist: mostPlayed null, total 0, getSongs length 0",
                new Playlist("e", 2).mostPlayed() == null && new Playlist("e", 2).totalSeconds() == 0
                        && new Playlist("e", 2).getSongs().length == 0);
    }

    private static void invalidCases() {
        System.out.println("== invalid ==");

        Artist bad = new Artist(null, "  ", 1899);
        check("blank artist -> Unknown artist, other, year 0",
                bad.getName().equals("Unknown artist") && bad.getGenre().equals("other") && bad.getDebutYear() == 0);
        check("unknown year: toString without year, never active",
                bad.toString().equals("Unknown artist (other)") && !bad.isActiveIn(2026));
        check("debut year 2027 -> 0", new Artist("x", "y", 2027).getDebutYear() == 0);

        Song s = new Song("   ", null, 0);
        check("blank song -> Untitled, unknown artist, length 0",
                s.getTitle().equals("Untitled") && s.getArtist().getName().equals("Unknown artist")
                        && s.getSeconds() == 0);
        check("seconds 3601 and -5 -> 0",
                new Song("t", null, 3601).getSeconds() == 0 && new Song("t", null, -5).getSeconds() == 0);
        check("unknown length -> -:--", s.duration().equals("-:--"));
        check("like with no plays -> false", !s.like() && s.getLikes() == 0);

        check("capacity 0 -> 1 and 500 -> 100",
                new Playlist("p", 0).getCapacity() == 1 && new Playlist("p", 500).getCapacity() == 100);
        check("blank playlist name -> New playlist", new Playlist(null, 3).getName().equals("New playlist"));

        Playlist p = new Playlist("p", 3);
        Song t = new Song("t", null, 10);
        p.add(t);
        check("add null and the same object twice -> false", !p.add(null) && !p.add(t) && p.getCount() == 1);
        check("get, remove and moveUp with a bad index",
                p.get(-1) == null && p.get(1) == null && p.remove(5) == null && !p.moveUp(1)
                        && p.getCount() == 1);
    }
}
