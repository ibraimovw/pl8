import java.util.*;

public class Task8 {
    static class Fraction {
        int numerator, denominator;

        Fraction(int numerator, int denominator){
            int g = gcd(Math.abs(numerator), Math.abs(denominator));
            this.numerator = numerator / g;
            this.denominator = denominator / g;
        }

        static int gcd(int a, int b){
            return b == 0 ? a : gcd(b, a % b);
        }

        Fraction add(Fraction other) {
            int num = this.numerator * other.denominator + other.numerator * this.denominator;
            int den = this.denominator * other.denominator;
            return new Fraction(num, den);
        }

        public String toString() {
            return numerator + "/" + denominator;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Fraction f1 = new Fraction(sc.nextInt(), sc.nextInt());
        Fraction f2 = new Fraction(sc.nextInt(), sc.nextInt());
        System.out.println(f1.add(f2));
    }
}
