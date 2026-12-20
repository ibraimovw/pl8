import java.util.*;

public class Task7 {
    static class Student {
        String name;
        int mathScore, physicsScore, chemistryScore;

        Student(String name, int math, int physics, int chemistry) {
            this.name = name;
            this.mathScore = math;
            this.physicsScore = physics;
            this.chemistryScore = chemistry;
        }

        double average() {
            return (mathScore + physicsScore + chemistryScore) / 3.0;
        }

        boolean hasPassed() {
            return mathScore >= 50 && physicsScore >= 50 && chemistryScore >= 50;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            Student s = new Student(sc.next(), sc.nextInt(), sc.nextInt(), sc.nextInt());
            if (s.hasPassed()) {
                System.out.printf(Locale.US, "%s %.1f%n", s.name, s.average());
            }
        }
    }
}
