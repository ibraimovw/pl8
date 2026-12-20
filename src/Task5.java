import java.util.*;

public class Task5 {
    static class BankAccount {
        String accountNumber;
        int balance;

        BankAccount(String accountNumber, int balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        void deposit(int amount) {
            balance += amount;
        }

        void withdraw(int amount) {
            if (amount <= balance) {
                balance -= amount;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount acc = new BankAccount("001", sc.nextInt());

        while (sc.hasNext()) {
            String cmd = sc.next();
            int amount = sc.nextInt();
            if (cmd.equals("deposit")) {
                acc.deposit(amount);
            } else if (cmd.equals("withdraw")) {
                acc.withdraw(amount);
            }
        }

        System.out.println(acc.balance);
    }
}
