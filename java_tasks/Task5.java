// Print a number triangle where row i contains the digit i repeated i times (1, 22, 333, ...) for a user-given n.
import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i % 10);
            }
            System.out.println();
        }
    }
}
