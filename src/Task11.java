import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.*;

public class Task11 {
    static class Date implements Comparable<Date> {
        int day, month, year;

        Date(int day, int month, int year) {
            this.day = day;
            this.month = month;
            this.year = year;
        }

        boolean isValidDate() {
            try {
                LocalDate.of(year, month, day);
                return true;
            } catch (Exception e) {
                return false;
            }
        }

        void updateDate(int d, int m, int y) {
            if (new Date(d, m, y).isValidDate()) {
                day = d; month = m; year = y;
            } else {
                System.out.println("Error: invalid date");
            }
        }

        String getDayOfWeek() {
            if (!isValidDate()) return "Invalid date";
            return LocalDate.of(year, month, day)
                    .getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        }

        long calculateDifference(Date o) {
            if (!isValidDate() || !o.isValidDate()) {
                System.out.println("Error: invalid date");
                return -1;
            }
            long d1 = LocalDate.of(year, month, day).toEpochDay();
            long d2 = LocalDate.of(o.year, o.month, o.day).toEpochDay();
            return Math.abs(d1 - d2);
        }

        void printDate() {
            if (!isValidDate()) {
                System.out.println("Invalid date");
                return;
            }
            String m = LocalDate.of(year, month, day)
                    .getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
            System.out.println(m + " " + day + ", " + year);
        }
        public int compareTo(Date o) {
            if (year != o.year) return year - o.year;
            if (month != o.month) return month - o.month;
            return day - o.day;
        }
    }
    public static void main(String[] args) {
        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);
        Date bad = new Date(29, 2, 2023);

        System.out.println("d1 valid: " + d1.isValidDate());
        System.out.println("bad valid: " + bad.isValidDate());

        d1.updateDate(31, 4, 2023);
        d1.updateDate(15, 5, 2023);
        d1.printDate();

        System.out.println("Day: " + d2.getDayOfWeek());
        System.out.println("Diff: " + d1.calculateDifference(d2) + " days");
        d1.calculateDifference(bad);

        ArrayList<Date> list = new ArrayList<>(Arrays.asList(d2, d1, new Date(10, 5, 2023)));
        Collections.sort(list);
        for (Date d : list) d.printDate();
    }
}