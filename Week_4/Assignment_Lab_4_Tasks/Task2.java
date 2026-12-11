import java.util.Scanner;

class SavingAccount {
    private String name;
    private double balance;

    SavingAccount(String n, double b) {
        name = n;
        balance = b;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Amount deposited");
    }

    void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Not enough balance");
        } else {
            balance = balance - amount;
            System.out.println("Amount withdrawn");
        }
    }

    void checkBalance() {
        System.out.println("Name: " + name);
        System.out.println("Balance: " + balance);
    }
}

public class Task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter starting balance: ");
        double start = sc.nextDouble();

        SavingAccount acc = new SavingAccount(name, start);

        int choice = 0;
        while (choice != 4) {
            System.out.println();
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check balance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter amount: ");
                    double d = sc.nextDouble();
                    acc.deposit(d);
                    break;
                case 2:
                    System.out.print("Enter amount: ");
                    double w = sc.nextDouble();
                    acc.withdraw(w);
                    break;
                case 3:
                    acc.checkBalance();
                    break;
                case 4:
                    System.out.println("Bye");
                    break;
                default:
                    System.out.println("Wrong choice");
            }
        }
    }
}
