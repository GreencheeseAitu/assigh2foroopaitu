[- - > Playlist assignment < - -]

By Askar Danial IT-2606

What this program does:
In this repository I made the core of a simple music app in Java with Artist, Song, and Playlist classes. An artist never changes after it is created, while a song belongs to one artist and counts its plays and likes. A playlist keeps songs in a plain fixed-size array in order, and the same song object can be in several playlists at once. Bad inputs never crash the program, they just turn into default unknown values like "Unknown artist" or 0.

General explanation of the code:
- - On the class "Artist.java" you can find final fields for name, genre, and debutYear, no setters, simple checks, getters, isActiveIn(), and toString()
- - On the class "Song.java" there are title, artist, seconds, plus plays and likes counters. Also you can see play(), like() (max one like per play), likeRate(), duration(), and @Override toString()
- - On the class "Playlist.java" similar thing with a Song[] array and count: checking capacity (1 to 100), add() without duplicates, get(), remove() with shifting left, moveUp(), playAll(), totalSeconds(), mostPlayed(), getSongs() returning a copy, and printReport()
- - On "LabTests.java" - 10 checks for normal, boundary, invalid cases, and the copy check to make sure everything works right
- - On "Main.java" lies the main demo with 2 artists, 4 songs, broken artist and song, and 2 playlists sharing one song

Class diagram:
- i'll add later

How to Compile and Run:

- Open your terminal in the project root directory and run the following commands:

- Compile the source files
- javac -d out src/*.java

- Run the main program
- java -cp out Main

- Run the tests
- java -cp out LabTests

Screenshots: on doc document

Q&A section:
1) getArtist() can return the Artist object itself because all fields in Artist are final and there are no setters, so nobody can change it from outside. getSongs() must return a new array because arrays in Java can be changed — if I returned the real songs array, someone could write copy[0] = null and break the playlist.
2) The link between Playlist and Song is an aggregation because a song can live without the playlist. If you remove a song or drop the whole playlist, the same Song object still exists in memory and can still stay inside another playlist at the same time.
3) When I first tested likeRate() in LabTests, it kept returning 0.0 instead of 0.5 for 1 like and 2 plays. Coming from Python, I had written "return likes / plays;" and forgot that dividing two ints in Java cuts off the decimal part (so 1 / 2 gives 0, then becomes 0.0). After checking how Java handles division, I added "(double)" before likes so it returns "(double) likes / plays;".

AI use: due to i don't know java enough, i'm still browsering for some syntax questions
-  5 Java files in src/ and README.md. AI code completion in the IDE was turned off.
