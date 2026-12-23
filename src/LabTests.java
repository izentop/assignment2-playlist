public class LabTests {
  private static int passed = 0, failed = 0;

  private static void check(String name, boolean condition) {
    if (condition) {
      passed++;
      System.out.println("PASS " + name);
    } else {
      failed++;
      System.out.println("FAIL " + name);
    }
  }

  public static void main(String[] args) {
    Artist aru = new Artist("Aru Nova", "pop", 2018);
    check("artist toString with year", aru.toString().equals("Aru Nova (pop, since 2018)"));

    Song s = new Song("A", aru, 185);
    check("duration 185 is 3:05", s.duration().equals("3:05"));

    s.play();
    boolean liked = s.like();
    s.play();
    check("like after play works, likeRate is 0.5", liked && s.likeRate() == 0.5);

    Playlist p = new Playlist("P", 3);
    Song x = new Song("X", aru, 10);
    Song y = new Song("Y", aru, 20);
    Song z = new Song("Z", aru, 30);
    check("add three songs", p.add(x) && p.add(y) && p.add(z) && p.getCount() == 3);
    check("totalSeconds is 60", p.totalSeconds() == 60);

    y.play();
    y.play();
    x.play();
    check("mostPlayed returns Y", p.mostPlayed() == y);

    check("moveUp(1) swaps first two songs",
        p.moveUp(1) && p.get(0) == y && p.get(1) == x);

    check("remove(0) returns Y and shifts left without gaps",
        p.remove(0) == y && p.getCount() == 2 && p.get(0) == x && p.get(1) == z
            && p.get(2) == null);

    check("debut year 1900 is kept", new Artist("A", "g", 1900).getDebutYear() == 1900);
    check("debut year 2026 is kept", new Artist("A", "g", 2026).getDebutYear() == 2026);
    check("debut year 1899 becomes 0", new Artist("A", "g", 1899).getDebutYear() == 0);
    check("debut year 2027 becomes 0", new Artist("A", "g", 2027).getDebutYear() == 0);
    check("isActiveIn the debut year is true", aru.isActiveIn(2018));
    check("isActiveIn the year before debut is false", !aru.isActiveIn(2017));

    check("seconds 1 is kept", new Song("S", aru, 1).getSeconds() == 1);
    check("seconds 3600 is kept", new Song("S", aru, 3600).getSeconds() == 3600);
    check("seconds 3601 becomes 0", new Song("S", aru, 3601).getSeconds() == 0);

    check("capacity 0 becomes 1", new Playlist("P", 0).getCapacity() == 1);
    check("capacity 101 becomes 100", new Playlist("P", 101).getCapacity() == 100);

    Playlist two = new Playlist("T", 2);
    two.add(new Song("A", aru, 10));
    two.add(new Song("B", aru, 10));
    check("moveUp(0) is false", !two.moveUp(0));
    check("moveUp(count) is false", !two.moveUp(2));
    check("add to a full playlist is false", !two.add(new Song("C", aru, 10)));

    Artist bad = new Artist(null, "  ", 5);
    check("invalid artist gets unknown values",
        bad.getName().equals("Unknown artist") && bad.getGenre().equals("other")
            && bad.getDebutYear() == 0);
    check("unknown debut year is never active", !bad.isActiveIn(2020));
    check("unknown artist toString has no year", bad.toString().equals("Unknown artist (other)"));

    Song badSong = new Song(" ", null, -5);
    check("invalid song gets unknown values",
        badSong.getTitle().equals("Untitled") && badSong.getArtist() != null
            && badSong.getSeconds() == 0);
    check("unknown length duration is -:--", badSong.duration().equals("-:--"));

    Song fresh = new Song("F", aru, 60);
    check("like without play is false", !fresh.like() && fresh.getLikes() == 0);
    check("likeRate without plays is 0.0", fresh.likeRate() == 0.0);

    Playlist q = new Playlist(null, 3);
    check("blank playlist name replaced", q.getName().equals("New playlist"));
    check("add null is false", !q.add(null));
    Song once = new Song("Once", aru, 10);
    q.add(once);
    check("add the same object twice is false", !q.add(once) && q.getCount() == 1);
    check("remove bad index returns null",
        q.remove(-1) == null && q.remove(1) == null && q.getCount() == 1);
    check("empty playlist has no mostPlayed", new Playlist("E", 2).mostPlayed() == null);

    Song[] copy = q.getSongs();
    copy[0] = null;
    check("getSongs returns a copy", q.get(0) == once && copy.length == q.getCount());

    System.out.println();
    System.out.println("passed: " + passed + ", failed: " + failed);
  }
}
