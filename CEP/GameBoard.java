public class GameBoard {
    // # is a wall, space is a path
    private String[] maze = {
        "###########",
        "#         #",
        "# ## # ## #",
        "#    #    #",
        "# ##   ## #",
        "#         #",
        "###########"
    };

    // aggregation: these objects are made in PacmanGame and given to the board
    private Pacman pacman;
    private Ghost[] ghosts;
    private Food[] foods;

    public void setObjects(Pacman pacman, Ghost[] ghosts, Food[] foods) {
        this.pacman = pacman;
        this.ghosts = ghosts;
        this.foods = foods;
    }

    public int getRows() {
        return maze.length;
    }

    public int getCols() {
        return maze[0].length();
    }

    public boolean isWall(int row, int col) {
        return maze[row].charAt(col) == '#';
    }

    public void eatFood() {
        for (int i = 0; i < foods.length; i++) {
            if (!foods[i].isEaten() && foods[i].getPosition().isSame(pacman.getPosition())) {
                foods[i].eat();
                pacman.addScore(Food.POINTS);
            }
        }
    }

    public boolean allFoodEaten() {
        for (int i = 0; i < foods.length; i++) {
            if (!foods[i].isEaten()) {
                return false;
            }
        }
        return true;
    }

    public boolean isPacmanCaught() {
        for (int i = 0; i < ghosts.length; i++) {
            if (ghosts[i].getPosition().isSame(pacman.getPosition())) {
                return true;
            }
        }
        return false;
    }

    // decides which character to show in one box
    private char getSymbol(int row, int col) {
        Position current = new Position(row, col);

        for (int i = 0; i < ghosts.length; i++) {
            if (ghosts[i].getPosition().isSame(current)) {
                return 'G';
            }
        }

        if (pacman.getPosition().isSame(current)) {
            return 'P';
        }

        for (int i = 0; i < foods.length; i++) {
            if (!foods[i].isEaten() && foods[i].getPosition().isSame(current)) {
                return '.';
            }
        }

        if (isWall(row, col)) {
            return '#';
        }
        return ' ';
    }

    public void display() {
        for (int row = 0; row < getRows(); row++) {
            for (int col = 0; col < getCols(); col++) {
                System.out.print(getSymbol(row, col) + " ");
            }
            System.out.println();
        }
    }
}
