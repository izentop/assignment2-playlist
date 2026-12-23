public class Playlist {
  private final String name;
  private final Song[] songs;
  private int count;

  public Playlist(String name, int capacity) {
    this.name = (name == null || name.isBlank()) ? "New playlist" : name;
    int cap = capacity;
    if (cap < 1) {
      cap = 1;
    } else if (cap > 100) {
      cap = 100;
    }
    this.songs = new Song[cap];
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

  public Song get(int index) {
    if (index >= 0 && index < count) {
      return songs[index];
    }
    return null;
  }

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

  public boolean moveUp(int index) {
    if (index < 1 || index > count - 1) {
      return false;
    }
    Song tmp = songs[index];
    songs[index] = songs[index - 1];
    songs[index - 1] = tmp;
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

  public Song mostPlayed() {
    Song best = null;
    for (int i = 0; i < count; i++) {
      if (best == null || songs[i].getPlays() > best.getPlays()) {
        best = songs[i];
      }
    }
    return best;
  }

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
    return name + " | " + count + "/" + getCapacity()
        + " | " + String.format("%d:%02d", total / 60, total % 60);
  }

  public void printReport() {
    System.out.println(this);
    for (int i = 0; i < count; i++) {
      System.out.println((i + 1) + ". " + songs[i]);
    }
  }
}
