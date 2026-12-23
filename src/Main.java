public class Main {
  public static void main(String[] args) {
    Artist aru = new Artist("Aru Nova", "pop", 2018);
    Artist dan = new Artist("Dan Rock", "rock", 2005);

    Song sunrise = new Song("Sunrise", aru, 185);
    Song nightDrive = new Song("Night Drive", aru, 240);
    Song mine = new Song("Abu", dan, 200);
    Song thunder = new Song("Thunder", dan, 305);

    System.out.println(aru);
    System.out.println(dan);
    System.out.println("Same artist object: " + (sunrise.getArtist() == nightDrive.getArtist()));

    Artist badArtist = new Artist("  ", null, 1500);
    Song badSong = new Song("", null, 5000);
    System.out.println("Invalid artist -> " + badArtist);
    System.out.println("Invalid song -> " + badSong);
    System.out.println();

    Playlist morning = new Playlist("Morning", 5);
    morning.add(sunrise);
    morning.add(nightDrive);
    morning.add(mine);

    Playlist evening = new Playlist("Evening", 5);
    evening.add(mine);
    evening.add(thunder);

    for (int i = 0; i < 3; i++) {
      morning.playAll();
    }
    evening.playAll();

    sunrise.like();
    sunrise.like();
    nightDrive.like();
    mine.like();
    System.out.println("Extra like on Night Drive (plays 3, likes 1): " + nightDrive.like());
    System.out.println("Too many likes on Thunder (plays 1): " + thunder.like() + " then " + thunder.like());
    System.out.println();

    morning.printReport();
    System.out.println();
    evening.printReport();
    System.out.println();

    Song inMorning = morning.get(2);
    Song inEvening = evening.get(0);
    System.out.println("Same object in both playlists: " + (inMorning == inEvening));
    System.out.println("Plays in Morning: " + inMorning.getPlays()
        + ", plays in Evening: " + inEvening.getPlays());
    System.out.println();

    System.out.println("Most played in Morning: " + morning.mostPlayed());
    System.out.println("moveUp(2): " + morning.moveUp(2));
    System.out.println("moveUp(0): " + morning.moveUp(0));
    morning.printReport();
    Song removed = morning.remove(0);
    System.out.println("Removed: " + removed);
    morning.printReport();
    System.out.println();

    Song[] copy = morning.getSongs();
    System.out.println("Copy length: " + copy.length + ", playlist count: " + morning.getCount());
    copy[0] = null;
    System.out.println("After copy[0] = null, playlist still has: " + morning.get(0));
  }
}
