public class Food {
    public static final int POINTS = 10;

    private Position position;
    private boolean eaten;

    public Food(int row, int col) {
        position = new Position(row, col);
        eaten = false;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isEaten() {
        return eaten;
    }

    public void eat() {
        eaten = true;
    }
}
