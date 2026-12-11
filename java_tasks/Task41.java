// Create a checked custom exception InsufficientFundsException and use it in a withdraw() method. Show a case where a finally block runs even though the try block executes a return statement.
class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) {
        super(msg);
    }
}

class Account {
    double balance;

    Account(double balance) {
        this.balance = balance;
    }

    void withdraw(double amt) throws InsufficientFundsException {
        if (amt > balance) {
            throw new InsufficientFundsException("Need " + (amt - balance) + " more to withdraw " + amt);
        }
        balance -= amt;
        System.out.println("Withdrawn " + amt + ", balance is " + balance);
    }
}

public class Task41 {
    static int test() {
        try {
            System.out.println("In try block, about to return");
            return 1;
        } finally {
            System.out.println("In finally block, runs even after return");
        }
    }

    public static void main(String[] args) {
        Account acc = new Account(500);
        try {
            acc.withdraw(200);
            acc.withdraw(400);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("Transaction finished");
        }

        int r = test();
        System.out.println("test() returned " + r);
    }
}
