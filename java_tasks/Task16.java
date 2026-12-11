// Print a hollow diamond of stars for an odd n given by the user.
import java.util.Scanner;

public class Task16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an odd number: ");
        int n = sc.nextInt();
        if (n % 2 == 0 || n < 1) {
            System.out.println("n must be a positive odd number");
            return;
        }
        int mid = n / 2;
        for (int i = 0; i < n; i++) {
            int out = Math.abs(mid - i);
            for (int j = 0; j < out; j++) System.out.print(" ");
            System.out.print("*");
            int gap = n - 2 * out - 2;
            if (gap >= 0) {
                for (int j = 0; j < gap; j++) System.out.print(" ");
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
