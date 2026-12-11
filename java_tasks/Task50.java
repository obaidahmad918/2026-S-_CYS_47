// Compute the factorial of 50 without BigInteger by storing the digits in an int array. Print the full result.
public class Task50 {
    public static void main(String[] args) {
        int[] digits = new int[100];
        digits[0] = 1;
        int size = 1;

        for (int n = 2; n <= 50; n++) {
            int carry = 0;
            for (int i = 0; i < size; i++) {
                int prod = digits[i] * n + carry;
                digits[i] = prod % 10;
                carry = prod / 10;
            }
            while (carry > 0) {
                digits[size++] = carry % 10;
                carry /= 10;
            }
        }

        System.out.print("50! = ");
        for (int i = size - 1; i >= 0; i--) {
            System.out.print(digits[i]);
        }
        System.out.println();
    }
}
