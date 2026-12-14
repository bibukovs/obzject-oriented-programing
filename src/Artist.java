
public class Artist {
        private String name;
        private String surname;
        private String stageName;
        private Date birthdate;

        public Artist() {
            this.name = "невідомо";
            this.surname = "невідомо";
            this.stageName = "невідомо";
            this.birthdate = new Date();
        }

        public Artist(String name, String surname, String stageName, Date birthdate) {
            this.name = name;
            this.surname = surname;
            this.stageName = stageName;
            this.birthdate = birthdate;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getSurname() {
            return surname;
        }

        public void setSurname(String surname) {
            this.surname = surname;
        }

        public String getStageName() {
            return stageName;
        }

        public void setStageName(String stageName) {
            this.stageName = stageName;
        }

        public Date getBirthdate() {
            return birthdate;
        }

        public void setBirthdate(Date birthdate) {
            this.birthdate = birthdate;
        }

        public void printInfo() {
            System.out.println("Виконавець: " + name + " " + surname + " (" + stageName + ")");
            System.out.println("Дата народження: " + birthdate.format());
        }
}
