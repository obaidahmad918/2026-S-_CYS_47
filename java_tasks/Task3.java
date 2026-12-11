// Read three numbers and print the middle (median) one without using arrays or sorting.
import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();
        double mid;
        if ((a >= b && a <= c) || (a <= b && a >= c)) {
            mid = a;
        } else if ((b >= a && b <= c) || (b <= a && b >= c)) {
            mid = b;
        } else {
            mid = c;
        }
        System.out.println("Middle value: " + mid);
    }
}
