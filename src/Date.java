public class Date {
        private int day;
        private int month;
        private int year;

        public Date() {
            this.day = 1;
            this.month = 1;
            this.year = 2000;
        }

        public Date(int day, int month, int year) {
            this();
            setDay(day);
            setMonth(month);
            setYear(year);
        }

        public int getDay() {
            return day;
        }

        public void setDay(int day) {
            if (day < 1 || day > 31) {
                System.out.println("Некоректний день: " + day);
                return;
            }
            this.day = day;
        }

        public int getMonth() {
            return month;
        }

        public void setMonth(int month) {
            if (month < 1 || month > 12) {
                System.out.println("Некоректний місяць: " + month);
                return;
            }
            this.month = month;
        }

        public int getYear() {
            return year;
        }

        public void setYear(int year) {
            if (year < 1) {
                System.out.println("Некоректний рік: " + year);
                return;
            }
            this.year = year;
        }

        public String format() {
            return String.format("%02d.%02d.%04d", day, month, year);
        }

        public void printInfo() {
            System.out.println(format());
        }
    }
