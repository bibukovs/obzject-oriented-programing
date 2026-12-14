public class LiveTrack extends Track {
    private int applauseSeconds;

    public LiveTrack() {
        this.applauseSeconds = 0;
    }

    public LiveTrack(String title, int durationSeconds, Date releaseDate, int applauseSeconds) {
        super(title, durationSeconds, releaseDate);
        this.applauseSeconds = applauseSeconds;
    }

    public int getApplauseSeconds() { return applauseSeconds; }

    public void setApplauseSeconds(int applauseSeconds) {
        if (applauseSeconds < 0) {
            System.out.println("Некоректна тривалість оплесків: " + applauseSeconds);
            return;
        }
        this.applauseSeconds = applauseSeconds;
    }

    @Override
    public int getPlayTime() {
        return super.getPlayTime() + applauseSeconds;
    }

    @Override
    public String toString() {
        return super.toString() + ", концертний запис, оплески " + applauseSeconds + " с";
    }
}
