import java.util.Scanner;

class Bank {

    static double balance = 5000;

    public void withdraw(double amount) throws Exception {

        if (amount < 0) {
            throw new Exception("Invalid amount: cannot withdraw negative value");
        }

        if (amount > balance) {
            throw new Exception("Insufficient balance");
        }

        balance = balance - amount;

        System.out.println("Withdrawal successful");
        System.out.println("Withdrawn amount: " + amount);
        System.out.println("Updated balance: " + balance);
    }
}

public class Throw_scanner_finally_custom8 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank b = new Bank();

        try {
            System.out.print("Enter withdrawal amount: ");
            double amount = sc.nextDouble();

            b.withdraw(amount);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Transaction Completed");
            sc.close();
        }
    }
}