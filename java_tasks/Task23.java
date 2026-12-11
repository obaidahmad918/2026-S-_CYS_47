// Convert a decimal number to binary without using Integer.toBinaryString(). Solve it once with a loop and once with recursion.
import java.util.Scanner;

public class Task23 {
    static String loopBinary(int n) {
        if (n == 0) return "0";
        String s = "";
        while (n > 0) {
            s = (n % 2) + s;
            n /= 2;
        }
        return s;
    }

    static String recBinary(int n) {
        if (n < 2) return String.valueOf(n);
        return recBinary(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        String sign = "";
        if (n < 0) {
            sign = "-";
            n = -n;
        }
        System.out.println("Loop: " + sign + loopBinary(n));
        System.out.println("Recursion: " + sign + recBinary(n));
    }
}
