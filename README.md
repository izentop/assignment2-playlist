# Assignment 2: Playlist

## 1. What the program does

This program is the core of a small music app. An `Artist` never changes after it is created. A `Song` belongs to one artist and counts its plays and likes. A `Playlist` keeps songs in a fixed order in an array, and one song can be in several playlists. Wrong values are not replaced with invented ones: they are stored as unknown ("Unknown artist", "Untitled" or 0).

![Class diagram](docs/classes.png)

## 2. How to compile and run

```bash
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Java 17 or newer is required.

Main output:

![Main](docs/screenshots/main.png)

All tests passing:

![Tests](docs/screenshots/tests.png)

## 3. In my own words

**Why may getArtist() return the object itself, while getSongs() must return a new array?**
An `Artist` cannot change: all its fields are `final` and it has no setters. So it is safe to give the object to other code. An array can be changed. If `getSongs()` returned the real `songs` array, other code could remove or reorder songs and break `count` and the rules of `Playlist`. A new array is a copy of the references, so changing the copy does not change the playlist.

**Why is the link between Playlist and Song an aggregation?**
A playlist holds songs, but it does not own them. A song exists without any playlist, and the same song object can be in two playlists at the same time. If a playlist is deleted, the songs stay.

**A bug I met:**
I had small syntax errors and typos, for example a missing bracket. The compiler showed the line with `javac -d out src/*.java`. I read the message, fixed the line and compiled again.

## 4. AI use

Tool: Claude (Anthropic). Used for: learning Java syntax and this topic, seeing an example of how to write a PlantUML diagram, finding problems in my code and getting a code review.
