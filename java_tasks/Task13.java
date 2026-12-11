// Create a BankAccount class with a private balance and methods deposit(), withdraw() (reject overdrafts) and getBalance(). Simulate 5 mixed operations and print the balance after each.
class BankAccount {
    private double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    void deposit(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }
        balance += amt;
    }

    void withdraw(double amt) {
        if (amt <= 0) {
            System.out.println("Invalid withdraw amount");
        } else if (amt > balance) {
            System.out.println("Insufficient balance, withdrawal rejected");
        } else {
            balance -= amt;
        }
    }

    double getBalance() {
        return balance;
    }
}

public class Task13 {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(1000);

        acc.deposit(500);
        System.out.println("Balance: " + acc.getBalance());

        acc.withdraw(300);
        System.out.println("Balance: " + acc.getBalance());

        acc.withdraw(5000);
        System.out.println("Balance: " + acc.getBalance());

        acc.deposit(-50);
        System.out.println("Balance: " + acc.getBalance());

        acc.withdraw(1200);
        System.out.println("Balance: " + acc.getBalance());
    }
}
