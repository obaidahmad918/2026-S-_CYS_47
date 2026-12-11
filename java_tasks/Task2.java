// Swap two int variables without using a third variable. Print the values before and after swapping.
public class Task2 {
    public static void main(String[] args) {
        int a = 15, b = 42;
        System.out.println("Before: a = " + a + ", b = " + b);
        a = a + b;
        b = a - b;
        a = a - b;
        System.out.println("After: a = " + a + ", b = " + b);
    }
}
