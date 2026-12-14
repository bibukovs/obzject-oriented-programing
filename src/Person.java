public abstract class Person implements Dated {
    private String name;
    private String surname;
    private Date birthdate;

    public Person() {
        this.name = "невідомо";
        this.surname = "невідомо";
        this.birthdate = new Date();
    }

    public Person(String name, String surname, Date birthdate) {
        this.name = name;
        this.surname = surname;
        this.birthdate = birthdate;
    }

    public String getName() { return name; }
    public String getSurname() { return surname; }
    public Date getBirthdate() { return birthdate; }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            System.out.println("Некоректне ім'я: " + name);
            return;
        }
        this.name = name;
    }

    public void setSurname(String surname) {
        if (surname == null || surname.isBlank()) {
            System.out.println("Некоректне прізвище: " + surname);
            return;
        }
        this.surname = surname;
    }

    public void setBirthdate(Date birthdate) {
        if (birthdate == null) {
            System.out.println("Дата народження не задана");
            return;
        }
        this.birthdate = birthdate;
    }

    // роль людини: реалізує кожен підклас
    public abstract String getRole();

    @Override
    public Date getDate() {
        return birthdate;
    }

    @Override
    public String toString() {
        return getRole() + ": " + name + " " + surname + ", дата народження " + birthdate;
    }
}