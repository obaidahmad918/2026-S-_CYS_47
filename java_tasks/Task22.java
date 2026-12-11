// Read a 3x3 matrix, print its transpose, and report whether the matrix is symmetric.
import java.util.Scanner;

public class Task22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        System.out.println("Enter 9 numbers:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                m[i][j] = sc.nextInt();
            }
        }

        System.out.println("Transpose:");
        boolean sym = true;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(m[j][i] + " ");
                if (m[i][j] != m[j][i]) sym = false;
            }
            System.out.println();
        }
        System.out.println(sym ? "Matrix is symmetric" : "Matrix is not symmetric");
    }
}
