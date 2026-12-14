public class Artist extends Person {
    private String stageName;

    public Artist() {
        this.stageName = "невідомо";
    }

    public Artist(String name, String surname, Date birthdate, String stageName) {
        super(name, surname, birthdate);
        this.stageName = stageName;
    }

    public String getStageName() { return stageName; }

    public void setStageName(String stageName) {
        if (stageName == null || stageName.isBlank()) {
            System.out.println("Некоректне сценічне ім'я: " + stageName);
            return;
        }
        this.stageName = stageName;
    }

    @Override
    public String getRole() {
        return "виконавець";
    }

    @Override
    public String toString() {
        return super.toString() + ", сценічне ім'я " + stageName;
    }
}