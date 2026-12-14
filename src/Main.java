import java.util.ArrayList;

public class Main {

    static void printMonth(ArrayList<Dated> items, int month) {
        boolean found = false;
        for (Dated d : items) {
            if (d.getDate().getMonth() == month) {
                System.out.println(d);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Нічого немає");
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Олена", "Коваль", new Date(12, 4, 1998), "Сова");
        Date release = new Date(3, 4, 2026);

        Album album = new Album("Нічне місто", Genre.ELECTRONIC, artist);
        album.addTrack(new Track("Ліхтарі", 225, release));
        album.addTrack(new RadioEdit("Дах", 260, release, 45));
        album.addTrack(new LiveTrack("Метро", 178, release, 80));

        Album empty = new Album();           // другий об'єкт, без треків

        System.out.println(album.toShortString());   // Нічне місто — Сова: треків 3, тривалість 11:38
        System.out.println(empty.toShortString());   // невідомо — невідомо: треків 0, тривалість 0:00
        System.out.println(album);

        // зміни сеттерами — на іншому об'єкті
        empty.setTitle("Демо");

        // змінна батьківського типу
        Track t = new LiveTrack("Метро", 178, release, 80);
        System.out.println(t.getPlayTime());         // 258
        System.out.println(t);                       // рядок концертного запису
        // t.getApplauseSeconds();                   // не скомпілюється

        // перевірка в сеттерах
        LiveTrack live = new LiveTrack();
        live.setApplauseSeconds(-5);
        RadioEdit radio = new RadioEdit();
        radio.setCutSeconds(-1);

        // пошук
        System.out.println(album.findLongestTrack());   // «Метро»

        // ---- завдання із зірочкою ----
        // Person p = new Person();   // не компілюється: Person абстрактний

        ArrayList<Dated> items = new ArrayList<>();
        items.add(album.getArtist());                // людина (add)
        items.addAll(album.getTracks());             // усі треки (addAll)

        System.out.println("Місяць 4:");
        printMonth(items, 4);                        // людина і всі три треки
        System.out.println("Місяць 1:");
        printMonth(items, 1);                        // Нічого немає
    }
}