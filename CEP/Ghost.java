public class Ghost {
    private Position position; // composition

    public Ghost(int row, int col) {
        position = new Position(row, col);
    }

    public Position getPosition() {
        return position;
    }

    // ghost keeps picking a random direction until it finds a free one
    public void move(GameBoard board) {
        boolean moved = false;

        while (!moved) {
            int row = position.getRow();
            int col = position.getCol();
            int direction = (int) (Math.random() * 4); // 0, 1, 2 or 3

            if (direction == 0) {
                row--;
            } else if (direction == 1) {
                row++;
            } else if (direction == 2) {
                col--;
            } else {
                col++;
            }

            if (!board.isWall(row, col)) {
                position.setPosition(row, col);
                moved = true;
            }
        }
    }
}
