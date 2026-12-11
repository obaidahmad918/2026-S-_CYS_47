// Read an integer and print its digits in reverse order without converting it to a String. Trailing zeros must be kept (1200 prints 0021).
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long n = sc.nextLong();
        if (n < 0) {
            System.out.print("-");
            n = -n;
        }
        if (n == 0) {
            System.out.print(0);
        }
        while (n > 0) {
            System.out.print(n % 10);
            n = n / 10;
        }
        System.out.println();
    }
}
