
public class Main {
    public static void main(String[] args) {
        // 1. Альбом, створений конструктором з параметрами
        Artist owl = new Artist("Іван", "Петренко", "Сова", new Date(14, 3, 1998));
        Album first = new Album("Нічне місто", Genre.ELECTRONIC, owl);
        first.addTrack(new Track("Ліхтарі", 225, new Date(10, 2, 2025)));
        first.addTrack(new Track("Міст", 260, new Date(10, 2, 2025)));
        first.addTrack(new Track("Світанок", 178, new Date(21, 3, 2026)));

        // 2. Альбом за замовчуванням, заповнений сеттерами
        Album second = new Album();
        second.setTitle("Тепла осінь");
        second.setGenre(Genre.JAZZ);
        second.getArtist().setName("Олена");
        second.getArtist().setSurname("Коваль");
        second.getArtist().setStageName("Клен");
        second.getArtist().getBirthdate().setDay(5);
        second.getArtist().getBirthdate().setMonth(9);
        second.getArtist().getBirthdate().setYear(2001);

        Track rain = new Track();
        rain.setTitle("Дощ");
        rain.setDurationSeconds(195);
        rain.getReleaseDate().setYear(2024);
        second.addTrack(rain);
        second.addTrack(new Track("Листя", 241, new Date(1, 10, 2024)));
        second.addTrack(new Track("Туман", 207, new Date(15, 11, 2025)));

        // 3. Порожній альбом
        Album empty = new Album();

        Album[] albums = {first, second, empty};
        for (Album album : albums) {
            System.out.println();
            album.printInfo();
            album.printShortInfo();
        }

        System.out.println("\n--- Геттери ---");
        System.out.println("Назва: " + first.getTitle());
        System.out.println("Жанр: " + first.getGenre().getTitle());
        System.out.println("Рік народження: " + first.getArtist().getBirthdate().getYear());
        System.out.println("Загальна тривалість, с: " + first.getTotalDuration());

        System.out.println("\n--- Зміна стану ---");
        first.getArtist().setStageName("Нічна Сова");
        first.printInfo();
        first.printShortInfo();

        System.out.println("\n--- Некоректні значення ---");
        first.getTracks().get(0).setDurationSeconds(0);
        first.getArtist().getBirthdate().setMonth(13);

        System.out.println("\n--- Найдовший трек ---");
        printLongest(first);
        printLongest(empty);

        System.out.println("\n--- Треки за роком ---");
        System.out.println("Треків у 2025 році: " + first.countByYear(2025));
    }

    private static void printLongest(Album album) {
        Track longest = album.findLongestTrack();
        if (longest == null) {
            System.out.println("Треків немає, найдовший трек не знайдено");
        } else {
            System.out.println("Найдовший трек: " + longest.getTitle()
                    + ", " + longest.getDurationSeconds() + " с");
        }
    }
}