
public class Track {
    private String title;
    private int durationSeconds;
    private Date releaseDate;

    public Track() {
        this.title = "невідомо";
        this.durationSeconds = 0;   // позначка «ще не заповнено»
        this.releaseDate = new Date();
    }

    public Track(String title, int durationSeconds, Date releaseDate) {
        this();
        this.title = title;
        setDurationSeconds(durationSeconds);
        this.releaseDate = releaseDate;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(int durationSeconds) {
        if (durationSeconds <= 0) {
            System.out.println("Некоректна тривалість: " + durationSeconds);
            return;
        }
        this.durationSeconds = durationSeconds;
    }

    public Date getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(Date releaseDate) {
        this.releaseDate = releaseDate;
    }

    public void printInfo() {
        System.out.println("  " + title + ", тривалість: " + durationSeconds
                + " с, дата виходу: " + releaseDate.format());
    }
}