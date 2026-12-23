# Assignment 2. Playlist

Object-Oriented Programming (Java), Astana IT University
Author: Amirlan Kurmanali

## 1. What the program does

This is the core of a small music app. An `Artist` is created once and never changes. A `Song` belongs to one artist and counts how many times it was played and liked. A `Playlist` keeps songs in a fixed order inside an array, and the same song object can be in several playlists at the same time. Every class checks its own data, so bad input is replaced by an "unknown" value (like `"Unknown artist"` or `0`) and the program never crashes.

![Class diagram](docs/classes.png)

- Playlist to Song is an **aggregation** (0..* songs, a song lives without the playlist).
- Song to Artist is an **association** (many songs, one artist).

## 2. How to compile and run

Java 17 or newer. From the project folder:

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Output of `Main`:

![Main output](docs/screenshots/main_output.png)

All tests pass (37 passed, 0 failed):

![Tests](docs/screenshots/tests_passed.png)

## 3. In my own words

**Why can `getArtist()` return the object itself, but `getSongs()` must return a new array?**
`Artist` is immutable. All its fields are final and it has no setters, so even if someone gets the real object, they cannot change it. The `songs` array inside `Playlist` is different. If `getSongs()` returned the real array, outside code could write `null` into it or put another song there, and the playlist would break (for example `count` would not match the array anymore). That is why it returns a copy of length `count`. The song objects inside are the same, but the array is new.

**Why is the link between Playlist and Song an aggregation?**
A playlist only collects songs, it does not own them. A song is created outside the playlist, it can be in two playlists at once, and if a playlist is deleted the song still exists. In `Main` the song "Long Road" is in both "Morning" and "Gym" and has the same number of plays in both, because it is one object.

**One bug I met and how I fixed it.**
In `Main` I wanted to show that a song cannot get more likes than plays. I printed `wind.like()` three times in a row and expected `false`, but the first one printed `true`. The method was correct. "Wind of Altai" had 2 plays and only 1 like at that moment, so one more like was still allowed. I fixed the demo: I give the song 2 likes first and then show that the third like returns `false`.

## 4. AI use

Tool: Claude (Anthropic). The teacher allowed AI for this assignment.
Claude wrote the code of all five classes, the tests, the class diagram, the screenshots and this README from the assignment text. I read the code and checked that it compiles and that all tests pass. AI code completion in the IDE was turned off.
