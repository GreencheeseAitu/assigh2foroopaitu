public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Timur", "rock", 2020);
        Artist badArtist = new Artist(" ", "", 1800);
        System.out.println("Bad artist: " + badArtist);

        Song s1 = new Song("Danial", a1, 200);
        Song s2 = new Song("Bad Apple", a1, 205);
        Song s3 = new Song("MEW MEW MAGIC SWORD", a2, 185);
        Song s4 = new Song("Night", a2, 250);
        Song badSong = new Song("", null, -10);
        System.out.println("Bad song: " + badSong);

        Playlist p1 = new Playlist("Morning", 5);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        Playlist p2 = new Playlist("Evening", 5);
        p2.add(s3);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p1.playAll();
        p2.playAll();

        s1.like();
        s3.like();
        s3.like();

        p1.printReport();
        p2.printReport();

        System.out.println("Shared plays in p1: " + p1.get(2).getPlays());
        System.out.println("Shared plays in p2: " + p2.get(0).getPlays());

        System.out.println("Most played in p1: " + p1.mostPlayed());

        p1.moveUp(2);
        p1.remove(0);
        p1.printReport();

        Song[] copy = p2.getSongs();
        copy[0] = null;
        System.out.println("copy[0]: " + copy[0]);
        System.out.println("p2.get(0): " + p2.get(0));
    }
}
