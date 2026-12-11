// Solve the N-Queens problem for N = 6. Print the total number of solutions and display one valid board.
public class Task44 {
    static int N = 6;
    static int[] col = new int[N];
    static int total = 0;
    static int[] firstSolution = null;

    static boolean safe(int row, int c) {
        for (int r = 0; r < row; r++) {
            if (col[r] == c || Math.abs(col[r] - c) == row - r) {
                return false;
            }
        }
        return true;
    }

    static void solve(int row) {
        if (row == N) {
            total++;
            if (firstSolution == null) firstSolution = col.clone();
            return;
        }
        for (int c = 0; c < N; c++) {
            if (safe(row, c)) {
                col[row] = c;
                solve(row + 1);
            }
        }
    }

    public static void main(String[] args) {
        solve(0);
        System.out.println("Total solutions for N = " + N + ": " + total);
        System.out.println("One valid board:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(firstSolution[i] == j ? "Q " : ". ");
            }
            System.out.println();
        }
    }
}
