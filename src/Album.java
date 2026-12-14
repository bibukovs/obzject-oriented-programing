import java.util.ArrayList;

    import java.util.ArrayList;
import java.util.ArrayList;

public class Album {
    private String title;
    private Genre genre;
    private Artist artist;
    private ArrayList<Track> tracks;

    public Album() {
        this.title = "невідомо";
        this.genre = Genre.ROCK;
        this.artist = new Artist();
        this.tracks = new ArrayList<>();
    }

    public Album(String title, Genre genre, Artist artist) {
        this.title = title;
        this.genre = genre;
        this.artist = artist;
        this.tracks = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }

    public Artist getArtist() {
        return artist;
    }

    public void setArtist(Artist artist) {
        this.artist = artist;
    }

    public ArrayList<Track> getTracks() {
        return tracks;
    }

    public void addTrack(Track track) {
        tracks.add(track);
    }

    public int getTotalDuration() {
        int sum = 0;
        for (Track track : tracks) {
            sum += track.getDurationSeconds();
        }
        return sum;
    }

    public Track findLongestTrack() {
        if (tracks.isEmpty()) {
            return null;
        }
        Track longest = tracks.get(0);
        for (Track track : tracks) {
            if (track.getDurationSeconds() > longest.getDurationSeconds()) {
                longest = track;
            }
        }
        return longest;
    }

    public void printInfo() {
        System.out.println("Альбом: " + title);
        System.out.println("Жанр: " + genre.getTitle());
        artist.printInfo();
        if (tracks.isEmpty()) {
            System.out.println("Треків немає");
            return;
        }
        System.out.println("Треки:");
        for (Track track : tracks) {
            track.printInfo();
        }
    }

    public void printShortInfo() {
        int total = getTotalDuration();
        System.out.printf("%s — %s: треків %d, тривалість %d:%02d%n",
                title, artist.getStageName(), tracks.size(), total / 60, total % 60);
    }

    public int countByYear(int year) {
        int count = 0;
        for (Track track : tracks) {
            if (track.getReleaseDate().getYear() == year) {
                count++;
            }
        }
        return count;
    }
}