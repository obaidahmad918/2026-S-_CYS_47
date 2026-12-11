// Print all Armstrong numbers between 1 and 1000.
public class Task26 {
    public static void main(String[] args) {
        for (int i = 1; i <= 1000; i++) {
            int digits = String.valueOf(i).length();
            int n = i, sum = 0;
            while (n > 0) {
                int d = n % 10;
                int p = 1;
                for (int k = 0; k < digits; k++) p *= d;
                sum += p;
                n /= 10;
            }
            if (sum == i) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }
}
