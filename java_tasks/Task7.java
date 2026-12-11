// Repeatedly add the digits of a number until a single digit remains (for example 9875 gives 29, then 11, then 2).
import java.util.Scanner;

public class Task7 {
    static int digitSum(int n) {
        int s = 0;
        while (n > 0) {
            s += n % 10;
            n /= 10;
        }
        return s;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = Math.abs(sc.nextInt());
        System.out.print(n);
        while (n >= 10) {
            n = digitSum(n);
            System.out.print(" -> " + n);
        }
        System.out.println();
    }
}
