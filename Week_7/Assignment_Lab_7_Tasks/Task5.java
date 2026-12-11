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

    @Override
    public String toString() {
        return "Account No: " + number + ", Amount: " + amount;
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

    @Override
    public String toString() {
        return "Client Id: " + id + "\n" + personDetails;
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

public class Task5 {
    public static void main(String[] args) {
        Person p = new Person("Ali", "35202-1111111-1", "0300-1111111");
        Client c = new Client(p);
        Account a = new Account("A101", 5000, c);
        Bank b = new Bank("UET Bank");

        System.out.println(p);
        System.out.println(c);
        System.out.println(a);
        System.out.println(b);

        p.setName("Ali Khan");
        System.out.println("New name: " + p.getName());
    }
}
