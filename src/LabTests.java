public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru", "pop", 2018);
        Song s = new Song("Sky", a, 185);
        Song s2 = new Song("Rain", a, 120);
        Playlist p = new Playlist("Mix", 3);

        // normal
        check("artist active in 2020", a.isActiveIn(2020));
        s.play();
        s.play();
        s.like();
        check("like rate works", s.likeRate() == 0.5 && s.duration().equals("3:05"));
        p.add(s);
        p.add(s2);
        check("move up swaps songs", p.moveUp(1) && p.get(0) == s2);

        // boundary
        Artist aMin = new Artist("Old", "rock", 1900);
        check("year 1900 is ok", aMin.getDebutYear() == 1900);
        Song sMax = new Song("Long", a, 3600);
        check("3600 seconds is ok", sMax.getSeconds() == 3600 && sMax.duration().equals("60:00"));
        Playlist pBig = new Playlist("Big", 150);
        check("capacity stops at 100", pBig.getCapacity() == 100);

        // invalid
        Artist aBad = new Artist("  ", null, 1899);
        check("bad artist becomes unknown", aBad.getName().equals("Unknown artist") && aBad.getGenre().equals("other") && aBad.getDebutYear() == 0);
        Song sBad = new Song("", null, 0);
        check("bad song cannot be liked before play", !sBad.like() && sBad.getTitle().equals("Untitled") && sBad.duration().equals("-:--"));
        check("same song cannot be added twice", !p.add(s) && p.remove(5) == null);

        // copy
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("changing copy keeps playlist safe", p.get(0) == s2);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}
