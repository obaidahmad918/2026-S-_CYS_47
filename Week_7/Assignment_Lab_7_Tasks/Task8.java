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

    public Client addClient(Person p) {
        Client c = new Client(p);
        clList.add(c);
        return c;
    }

    public Account addAccount(String id, float amount, Client c) {
        Account a = new Account(id, amount, c);
        acList.add(a);
        c.addAccount(a);
        return a;
    }

    public Account searchAccount(String id) {
        for (Account a : acList) {
            if (a.getNumber().equals(id)) {
                return a;
            }
        }
        return null;
    }

    public Boolean removeClient(String id) {
        Client found = null;
        for (Client c : clList) {
            if (c.getId().equals(id)) {
                found = c;
            }
        }
        if (found == null) {
            return false;
        }
        acList.removeAll(found.getAcList());
        clList.remove(found);
        return true;
    }

    public float totalAmount() {
        float total = 0;
        for (Account a : acList) {
            total = total + a.getAmount();
        }
        return total;
    }

    public Client searchCustomerDetail(String cnic) {
        for (Client c : clList) {
            if (c.getPersonDetails().getCnic().equals(cnic)) {
                return c;
            }
        }
        return null;
    }
}

public class Task8 {
    public static void main(String[] args) {
        Bank bank = new Bank("UET Bank");

        Client ali = bank.addClient(new Person("Ali", "35202-1111111-1", "0300-1111111"));
        Client sara = bank.addClient(new Person("Sara", "35202-2222222-2", "0300-2222222"));

        bank.addAccount("A101", 5000, ali);
        bank.addAccount("A102", 3000, ali);
        bank.addAccount("A201", 10000, sara);

        System.out.println(bank);
        System.out.println("\n--- Clients ---");
        System.out.println(ali);
        System.out.println(sara);

        System.out.println("--- Deposit and withdraw ---");
        ali.deposit(1000, "A101");
        ali.withdraw(500, "A102");
        ali.withdraw(99999, "A102");
        ali.deposit(100, "A999");

        System.out.println("\n--- Totals ---");
        System.out.println("Ali total: " + ali.totalAmount());
        System.out.println("Bank total: " + bank.totalAmount());

        System.out.println("\n--- Search ---");
        Account acc = bank.searchAccount("A201");
        System.out.println(acc);
        System.out.println(bank.searchAccount("A000"));
        Client found = bank.searchCustomerDetail("35202-2222222-2");
        System.out.println(found);

        System.out.println("--- Remove client ---");
        System.out.println("Removed Ali: " + bank.removeClient(ali.getId()));
        System.out.println("Removed again: " + bank.removeClient(ali.getId()));
        System.out.println(bank);
        System.out.println("Bank total now: " + bank.totalAmount());
        System.out.println("A101 still in bank? " + (bank.searchAccount("A101") != null));
    }
}
