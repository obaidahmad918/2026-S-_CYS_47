// Remove duplicates from an int array while preserving the original order. Print the result without using any Collection class.
import java.util.Scanner;

public class Task19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter elements:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        int size = 0;
        for (int i = 0; i < n; i++) {
            boolean dup = false;
            for (int j = 0; j < size; j++) {
                if (a[j] == a[i]) {
                    dup = true;
                    break;
                }
            }
            if (!dup) {
                a[size++] = a[i];
            }
        }
        for (int i = 0; i < size; i++) System.out.print(a[i] + " ");
        System.out.println();
    }
}
