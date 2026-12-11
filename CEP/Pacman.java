public class Pacman {
    private Position position; // composition: Pacman creates its own position
    private int score;

    public Pacman(int row, int col) {
        position = new Position(row, col);
        score = 0;
    }

    public Position getPosition() {
        return position;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int points) {
        score = score + points;
    }

    // move one step, but not into a wall
    public void move(char key, GameBoard board) {
        int row = position.getRow();
        int col = position.getCol();

        if (key == 'W') {
            row--;
        } else if (key == 'S') {
            row++;
        } else if (key == 'A') {
            col--;
        } else if (key == 'D') {
            col++;
        }

        if (!board.isWall(row, col)) {
            position.setPosition(row, col);
        }
    }
}
