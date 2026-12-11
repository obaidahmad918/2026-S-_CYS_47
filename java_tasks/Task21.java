// Write a recursive method that computes x^n using fast exponentiation. Also count and print how many multiplications were performed for n = 30.
public class Task21 {
    static int mult = 0;

    static double power(double x, int n) {
        if (n == 0) return 1;
        double half = power(x, n / 2);
        mult++;
        double res = half * half;
        if (n % 2 == 1) {
            mult++;
            res = res * x;
        }
        return res;
    }

    public static void main(String[] args) {
        double result = power(2, 30);
        System.out.println("2^30 = " + (long) result);
        System.out.println("Multiplications: " + mult);
    }
}
