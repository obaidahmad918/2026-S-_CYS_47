import java.util.ArrayList;
import java.util.List;

class Client {
    private String id;
    private Person personDetails;
    private List<Account> acList;
    private static int count = 0;
}

class Person {
}

class Account {
}

public class Task3 {
    public static void main(String[] args) {
        Client c = new Client();
        System.out.println("Task 3: Client class created.");
    }
}
