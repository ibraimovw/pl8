import java.util.*;

public class Task1 {
    static class Student {
        String name, surname;
        int grade;

        Student(String name, String surname, int grade) {
            this.name = name;
            this.surname = surname;
            this.grade = grade;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Student> students = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            students.add(new Student(sc.next(), sc.next(), sc.nextInt()));
        }

        for (Student s : students) {
            if (s.grade > 75) {
                System.out.println(s.name + " " + s.surname + " " + s.grade);
            }
        }
    }
}
