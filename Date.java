class Date {
    int month;
    int day;
    int year;

    Date(int month, int day, int year) {
        this.month = month;
        this.day = day;
        this.year = year;
    }

    void displayDate() {
        System.out.printf("%d/%d/%d\n", month, day, year);
    }
}

class DateTest {
    public static void main(String[] args) {
        Date today = new Date(02, 20, 2008);
        today.displayDate();
    }
}
