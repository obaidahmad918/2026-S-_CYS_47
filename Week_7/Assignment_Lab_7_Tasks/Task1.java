import java.util.ArrayList;
import java.util.List;

class Bank {
    private String name;
    private List<Client> clList;
    private List<Account> acList;
}

class Client {
}

class Account {
}

public class Task1 {
    public static void main(String[] args) {
        Bank b = new Bank();
        System.out.println("Task 1: Bank class created.");
    }
}
