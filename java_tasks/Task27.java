// Create a Calculator class with overloaded add() methods for (int,int), (double,double), (int,int,int) and (String,String). Each method must print which version was called. Call them with mixed arguments such as add(5, 2.5), add('a', 1) and add("5", "2").
class Calculator {
    void add(int a, int b) {
        System.out.println("add(int, int) called: " + (a + b));
    }

    void add(double a, double b) {
        System.out.println("add(double, double) called: " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("add(int, int, int) called: " + (a + b + c));
    }

    void add(String a, String b) {
        System.out.println("add(String, String) called: " + (a + b));
    }
}

public class Task27 {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.add(5, 2.5);
        c.add('a', 1);
        c.add("5", "2");
        c.add(4, 6);
        c.add(1, 2, 3);
        c.add(2.5, 3.5);
    }
}
