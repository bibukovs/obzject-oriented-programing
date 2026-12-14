import java.util.ArrayList;

public class Album {
    private String title;
    private Genre genre;
    private Artist artist;
    private ArrayList<Track> tracks = new ArrayList<>();

    public Album() {
        this.title = "невідомо";
        this.genre = Genre.values()[0];      // підставте свій жанр за замовчуванням з лаб. 1
        this.artist = new Artist();
    }

    public Album(String title, Genre genre, Artist artist) {
        this.title = title;
        this.genre = genre;
        this.artist = artist;
    }

    public String getTitle() { return title; }
    public Genre getGenre() { return genre; }
    public Artist getArtist() { return artist; }
    public ArrayList<Track> getTracks() { return tracks; }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            System.out.println("Некоректна назва альбому: " + title);
            return;
        }
        this.title = title;
    }

    public void setGenre(Genre genre) {
        if (genre == null) {
            System.out.println("Жанр не заданий");
            return;
        }
        this.genre = genre;
    }

    public void setArtist(Artist artist) {
        if (artist == null) {
            System.out.println("Виконавець не заданий");
            return;
        }
        this.artist = artist;
    }

    public void addTrack(Track track) {
        if (track == null) {
            System.out.println("Трек не заданий");
            return;
        }
        tracks.add(track);
    }

    public int getTotalDuration() {
        int sum = 0;
        for (Track t : tracks) {
            sum += t.getPlayTime();
        }
        return sum;
    }

    public Track findLongestTrack() {
        if (tracks.isEmpty()) {
            return null;
        }
        Track best = tracks.get(0);
        for (Track t : tracks) {
            if (t.getPlayTime() > best.getPlayTime()) {
                best = t;
            }
        }
        return best;
    }

    // скорочений вивід
    public String toShortString() {
        return title + " — " + artist.getStageName() + ": треків " + tracks.size()
                + ", тривалість " + Track.formatTime(getTotalDuration());
    }

    @Override
    public String toString() {
        String result = "Альбом «" + title + "», " + genre.getTitle()
                + "\n" + artist;                // роль тепер виводить Person
        for (Track t : tracks) {
            result += "\n  " + t;
        }
        return result;
    }
}