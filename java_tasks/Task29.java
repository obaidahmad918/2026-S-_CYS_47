// Create an Employee class and a Manager subclass that overrides calculateSalary() and uses super. Store both types in one Employee array and print every salary.
class Employee {
    String name;
    double basic;

    Employee(String name, double basic) {
        this.name = name;
        this.basic = basic;
    }

    double calculateSalary() {
        return basic;
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String name, double basic, double bonus) {
        super(name, basic);
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return super.calculateSalary() + bonus;
    }
}

public class Task29 {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Hamza", 50000),
            new Manager("Ayesha", 80000, 20000),
            new Employee("Bilal", 45000),
            new Manager("Zain", 90000, 15000)
        };
        for (Employee e : staff) {
            System.out.println(e.name + ": " + e.calculateSalary());
        }
    }
}
