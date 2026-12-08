package practice_problem_04_wallet;

public class WalletTask01 {
    public static double deposit(double balance, double amount) {
        balance = balance + amount;
        return balance;
    }

    public static double withdraw(double balance, double amount) {
        if (amount <= balance) {
            balance = balance - amount;
        } else {
            System.out.println("Not enough balance");
        }
        return balance;
    }

    public static void main(String[] args) {
        double balance_1 = 500.0;
        double balance_2 = 1000.0;

        balance_1 = deposit(balance_1, 200.0);
        balance_2 = withdraw(balance_2, 300.0);

        System.out.println("Wallet 1 balance: " + balance_1);
        System.out.println("Wallet 2 balance: " + balance_2);
    }
}