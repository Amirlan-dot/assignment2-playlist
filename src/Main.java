/**
 * Demo of the music app core: artists, songs and two playlists that share one song.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2009);
        System.out.println(aru);
        System.out.println(steppe);
        System.out.println("Aru Nova active in 2015? " + aru.isActiveIn(2015));
        System.out.println("Aru Nova active in 2024? " + aru.isActiveIn(2024));

        System.out.println();
        System.out.println("=== Invalid input ===");
        Artist badArtist = new Artist("   ", null, 1850);
        Song badSong = new Song("", null, -40);
        System.out.println("Invalid artist -> " + badArtist);
        System.out.println("Invalid song   -> " + badSong);

        System.out.println();
        System.out.println("=== Songs ===");
        Song city = new Song("City Lights", aru, 185);
        Song amirlan = new Song("Amirlan", aru, 214);    // song titled with my name, same artist object
        Song road = new Song("Long Road", steppe, 260);
        Song wind = new Song("Wind of Altai", steppe, 198);
        System.out.println(city);
        System.out.println(amirlan);
        System.out.println(road);
        System.out.println(wind);
        System.out.println("City Lights and Amirlan share one Artist object: "
                + (city.getArtist() == amirlan.getArtist()));

        System.out.println();
        System.out.println("=== Two playlists ===");
        Playlist morning = new Playlist("Morning", 5);
        Playlist gym = new Playlist("Gym", 3);
        morning.add(city);
        morning.add(amirlan);
        morning.add(road);
        gym.add(road);              // the shared song
        gym.add(wind);
        System.out.println("Add the same song twice: " + morning.add(city));

        for (int i = 0; i < 3; i++) {
            morning.playAll();
        }
        gym.playAll();
        gym.playAll();

        city.like();
        city.like();
        amirlan.like();
        road.like();
        road.like();
        road.like();
        wind.like();
        wind.like();                // Wind of Altai: 2 plays, 2 likes
        System.out.println("Third like for Wind of Altai with only 2 plays: " + wind.like());
        System.out.printf("Like rate of City Lights: %.2f%n", city.likeRate());

        System.out.println();
        morning.printReport();
        System.out.println();
        gym.printReport();

        System.out.println();
        System.out.println("=== Shared song ===");
        System.out.println("Long Road plays in Morning: " + morning.get(2).getPlays());
        System.out.println("Long Road plays in Gym:     " + gym.get(0).getPlays());
        System.out.println("Same object in both playlists: " + (morning.get(2) == gym.get(0)));

        System.out.println();
        System.out.println("=== moveUp, remove, mostPlayed ===");
        System.out.println("moveUp(2): " + morning.moveUp(2));
        System.out.println("moveUp(0): " + morning.moveUp(0) + " (nothing before the first song)");
        morning.printReport();
        System.out.println("Most played in Morning: " + morning.mostPlayed().getTitle());
        Song removed = morning.remove(0);
        System.out.println("remove(0) took out: " + removed.getTitle());
        System.out.println("remove(10): " + morning.remove(10));
        morning.printReport();

        System.out.println();
        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("Changed copy[0] to null, playlist still has: " + morning.get(0).getTitle());
        System.out.println("Count is still " + morning.getCount());
    }
}
