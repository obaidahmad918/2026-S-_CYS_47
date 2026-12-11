class Account {
    private String number;
    private float amount;
    private Client acHolder;
    private static int count = 0;
}

class Client {
}

public class Task2 {
    public static void main(String[] args) {
        Account a = new Account();
        System.out.println("Task 2: Account class created.");
    }
}
