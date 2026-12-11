// Write a method that validates a 9x9 Sudoku grid, checking every row, every column and every 3x3 box.
public class Task48 {
    static boolean validate(int[][] g) {
        for (int i = 0; i < 9; i++) {
            boolean[] row = new boolean[10];
            boolean[] col = new boolean[10];
            for (int j = 0; j < 9; j++) {
                int r = g[i][j];
                int c = g[j][i];
                if (r < 1 || r > 9 || c < 1 || c > 9) return false;
                if (row[r] || col[c]) return false;
                row[r] = true;
                col[c] = true;
            }
        }
        for (int br = 0; br < 9; br += 3) {
            for (int bc = 0; bc < 9; bc += 3) {
                boolean[] seen = new boolean[10];
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        int v = g[br + i][bc + j];
                        if (seen[v]) return false;
                        seen[v] = true;
                    }
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[][] good = {
            {5, 3, 4, 6, 7, 8, 9, 1, 2},
            {6, 7, 2, 1, 9, 5, 3, 4, 8},
            {1, 9, 8, 3, 4, 2, 5, 6, 7},
            {8, 5, 9, 7, 6, 1, 4, 2, 3},
            {4, 2, 6, 8, 5, 3, 7, 9, 1},
            {7, 1, 3, 9, 2, 4, 8, 5, 6},
            {9, 6, 1, 5, 3, 7, 2, 8, 4},
            {2, 8, 7, 4, 1, 9, 6, 3, 5},
            {3, 4, 5, 2, 8, 6, 1, 7, 9}
        };
        System.out.println("Grid 1 valid: " + validate(good));

        int[][] bad = new int[9][];
        for (int i = 0; i < 9; i++) bad[i] = good[i].clone();
        bad[0][0] = 3;
        System.out.println("Grid 2 valid: " + validate(bad));

        int[][] boxBad = new int[9][];
        for (int i = 0; i < 9; i++) boxBad[i] = good[i].clone();
        int t = boxBad[0][0];
        boxBad[0][0] = boxBad[0][3];
        boxBad[0][3] = t;
        System.out.println("Grid 3 valid: " + validate(boxBad));
    }
}
