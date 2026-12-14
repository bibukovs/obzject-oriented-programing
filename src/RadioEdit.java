public class RadioEdit extends Track {
    private int cutSeconds;

    public RadioEdit() {
        this.cutSeconds = 0;
    }

    public RadioEdit(String title, int durationSeconds, Date releaseDate, int cutSeconds) {
        super(title, durationSeconds, releaseDate);
        this.cutSeconds = cutSeconds;
    }

    public int getCutSeconds() { return cutSeconds; }

    public void setCutSeconds(int cutSeconds) {
        if (cutSeconds < 0) {
            System.out.println("Некоректна кількість вирізаних секунд: " + cutSeconds);
            return;
        }
        this.cutSeconds = cutSeconds;
    }

    @Override
    public int getPlayTime() {
        return Math.max(0, super.getPlayTime() - cutSeconds);
    }

    @Override
    public String toString() {
        return super.toString() + ", радіоверсія, вирізано " + cutSeconds + " с";
    }
}