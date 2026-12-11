// Find the second largest value in an int array of 10 elements without sorting. The array may contain duplicates of the largest value.
import java.util.Scanner;

public class Task14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Enter 10 numbers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) max = arr[i];
        }
        boolean found = false;
        int second = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != max && (!found || arr[i] > second)) {
                second = arr[i];
                found = true;
            }
        }
        if (found) {
            System.out.println("Second largest: " + second);
        } else {
            System.out.println("No second largest, all elements are equal");
        }
    }
}
