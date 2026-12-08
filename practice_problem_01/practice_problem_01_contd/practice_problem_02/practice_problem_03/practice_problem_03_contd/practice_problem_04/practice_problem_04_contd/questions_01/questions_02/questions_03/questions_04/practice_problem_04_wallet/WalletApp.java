package practice_problem_04_wallet;

class Wallet {
    private static int counter = 0;
    private final int id;
    private double balance;
    private String lastWithdrawMode;

    Wallet() {
        counter = counter + 1;
        this.id = counter;
        this.balance = 0.0;
        this.lastWithdrawMode = "None";
    }

    Wallet(double balance) {
        counter = counter + 1;
        this.id = counter;
        this.balance = balance;
        this.lastWithdrawMode = "None";
    }

    public int getId() {
        return this.id;
    }

    public double getBalance() {
        return this.balance;
    }

    public String getLastWithdrawMode() {
        return this.lastWithdrawMode;
    }

    public void deposit(double amount) {
        this.balance = this.balance + amount;
    }

    public void withdraw(double amount) {
        if (amount <= this.balance) {
            this.balance = this.balance - amount;
            this.lastWithdrawMode = "NORMAL";
        } else {
            System.out.println("Insufficient balance in wallet " + this.id);
        }
    }

    public void withdraw(double amount, String mode) {
        if (amount <= this.balance) {
            this.balance = this.balance - amount;
            this.lastWithdrawMode = mode;
        } else {
            System.out.println("Insufficient balance in wallet " + this.id);
        }
    }
}

public class WalletApp {
    public static void addBonus(Wallet w, double amount) {
        w.deposit(amount);
    }

    public static void swapWallets(Wallet a, Wallet b) {
        Wallet temp = a;
        a = b;
        b = temp;
    }

    public static void main(String[] args) {
        Wallet w1 = new Wallet();
        Wallet w2 = new Wallet(500.0);

        w1.deposit(300.0);
        w2.withdraw(100.0, "ATM");

        addBonus(w1, 50.0);

        System.out.println("Before swap: w1 id=" + w1.getId() + ", w2 id=" + w2.getId());
        swapWallets(w1, w2);
        System.out.println("After swapWallets call: w1 id=" + w1.getId() + ", w2 id=" + w2.getId());

        System.out.println("Wallet " + w1.getId() + " balance: " + w1.getBalance());
        System.out.println("Wallet " + w2.getId() + " balance: " + w2.getBalance() + ", last mode: " + w2.getLastWithdrawMode());
    }
}