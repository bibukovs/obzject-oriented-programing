public class Track implements Dated {
    private String title;
    private int durationSeconds;
    private Date releaseDate;

    public Track() {
        this.title = "невідомо";
        this.durationSeconds = 0;
        this.releaseDate = new Date();
    }

    public Track(String title, int durationSeconds, Date releaseDate) {
        this.title = title;
        this.durationSeconds = durationSeconds;
        this.releaseDate = releaseDate;
    }

    public String getTitle() { return title; }
    public int getDurationSeconds() { return durationSeconds; }
    public Date getReleaseDate() { return releaseDate; }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            System.out.println("Некоректна назва треку: " + title);
            return;
        }
        this.title = title;
    }

    public void setDurationSeconds(int durationSeconds) {
        if (durationSeconds < 0) {
            System.out.println("Некоректна тривалість: " + durationSeconds);
            return;
        }
        this.durationSeconds = durationSeconds;
    }

    public void setReleaseDate(Date releaseDate) {
        if (releaseDate == null) {
            System.out.println("Дата виходу не задана");
            return;
        }
        this.releaseDate = releaseDate;
    }

    // скільки секунд трек звучить на альбомі
    public int getPlayTime() {
        return durationSeconds;
    }

    @Override
    public Date getDate() {
        return releaseDate;
    }

    public static String formatTime(int seconds) {
        return (seconds / 60) + ":" + String.format("%02d", seconds % 60);
    }

    @Override
    public String toString() {
        return title + " — " + formatTime(durationSeconds)
                + ", звучить " + formatTime(getPlayTime())
                + " (" + releaseDate + ")";
    }
}