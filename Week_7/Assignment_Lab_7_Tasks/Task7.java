import java.util.ArrayList;
import java.util.List;

class Person {
    private String name;
    private String cnic;
    private String phoneNo;

    public Person(String name, String cnic, String phoneNo) {
        this.name = name;
        this.cnic = cnic;
        this.phoneNo = phoneNo;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCnic() { return cnic; }
    public void setCnic(String cnic) { this.cnic = cnic; }

    public String getPhoneNo() { return phoneNo; }
    public void setPhoneNo(String phoneNo) { this.phoneNo = phoneNo; }

    @Override
    public String toString() {
        return "Name: " + name + ", CNIC: " + cnic + ", Phone: " + phoneNo;
    }
}

class Account {
    private String number;
    private float amount;
    private Client acHolder;
    private static int count = 0;

    public Account(String number, float amount, Client acHolder) {
        this.number = number;
        this.amount = amount;
        this.acHolder = acHolder;
        count++;
    }

    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }

    public float getAmount() { return amount; }
    public void setAmount(float amount) { this.amount = amount; }

    public Client getAcHolder() { return acHolder; }
    public void setAcHolder(Client acHolder) { this.acHolder = acHolder; }

    public static int getCount() { return count; }

    public float withdraw(float amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else if (amount > this.amount) {
            System.out.println("Not enough balance in account " + number);
        } else {
            this.amount = this.amount - amount;
        }
        return this.amount;
    }

    public float deposit(float amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else {
            this.amount = this.amount + amount;
        }
        return this.amount;
    }

    @Override
    public String toString() {
        return "Account No: " + number + ", Amount: " + amount
                + ", Holder: " + acHolder.getPersonDetails().getName();
    }
}

class Client {
    private String id;
    private Person personDetails;
    private List<Account> acList;
    private static int count = 0;

    public Client(Person personDetails) {
        count++;
        this.id = "C" + count;
        this.personDetails = personDetails;
        this.acList = new ArrayList<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public Person getPersonDetails() { return personDetails; }
    public void setPersonDetails(Person personDetails) { this.personDetails = personDetails; }

    public List<Account> getAcList() { return acList; }
    public void setAcList(List<Account> acList) { this.acList = acList; }

    public static int getCount() { return count; }

    public void addAccount(Account a) {
        acList.add(a);
    }

    private Account findAccount(String accNo) {
        for (Account a : acList) {
            if (a.getNumber().equals(accNo)) {
                return a;
            }
        }
        return null;
    }

    public float totalAmount() {
        float total = 0;
        for (Account a : acList) {
            total = total + a.getAmount();
        }
        return total;
    }

    public void withdraw(float amount, String accNo) {
        Account a = findAccount(accNo);
        if (a == null) {
            System.out.println("Account " + accNo + " not found for this client.");
        } else {
            float remaining = a.withdraw(amount);
            System.out.println("Remaining amount in " + accNo + ": " + remaining);
        }
    }

    public void deposit(float amount, String accNo) {
        Account a = findAccount(accNo);
        if (a == null) {
            System.out.println("Account " + accNo + " not found for this client.");
        } else {
            float current = a.deposit(amount);
            System.out.println("Current amount in " + accNo + ": " + current);
        }
    }

    @Override
    public String toString() {
        String s = "Client Id: " + id + "\n" + personDetails + "\nAccounts:\n";
        if (acList.isEmpty()) {
            s = s + "  (no accounts)\n";
        }
        for (Account a : acList) {
            s = s + "  " + a.getNumber() + " -> " + a.getAmount() + "\n";
        }
        return s;
    }
}

class Bank {
    private String name;
    private List<Client> clList;
    private List<Account> acList;

    public Bank(String name) {
        this.name = name;
        this.clList = new ArrayList<>();
        this.acList = new ArrayList<>();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Client> getClList() { return clList; }
    public void setClList(List<Client> clList) { this.clList = clList; }

    public List<Account> getAcList() { return acList; }
    public void setAcList(List<Account> acList) { this.acList = acList; }

    @Override
    public String toString() {
        return "Bank: " + name + ", Clients: " + clList.size() + ", Accounts: " + acList.size();
    }
}

public class Task7 {
    public static void main(String[] args) {
        Person p = new Person("Sara", "35202-2222222-2", "0300-2222222");
        Client c = new Client(p);
        Account a = new Account("A201", 10000, c);
        System.out.println(a);

        System.out.println("After deposit of 2000: " + a.deposit(2000));
        System.out.println("After withdraw of 500: " + a.withdraw(500));
        System.out.println("Try withdraw of 50000:");
        System.out.println("Amount now: " + a.withdraw(50000));
        System.out.println(a);
    }
}
