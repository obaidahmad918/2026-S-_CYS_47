// An array holds the numbers 1 to n with exactly one missing. Find the missing number without sorting and without using an extra array.
import java.util.Scanner;

public class Task30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.println("Enter " + (n - 1) + " numbers:");
        long sum = 0;
        for (int i = 0; i < n - 1; i++) {
            sum += sc.nextInt();
        }
        long expected = (long) n * (n + 1) / 2;
        System.out.println("Missing number: " + (expected - sum));
    }
}
