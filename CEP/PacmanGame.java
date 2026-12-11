import java.util.Scanner;

public class PacmanGame {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===== PACMAN =====");
        System.out.println("1. Easy (1 ghost)");
        System.out.println("2. Hard (2 ghosts)");
        System.out.print("Choose level: ");
        String level = input.nextLine();

        GameBoard board = new GameBoard();
        Pacman pacman = new Pacman(5, 5);

        Ghost[] ghosts;
        if (level.equals("2")) {
            ghosts = new Ghost[2];
            ghosts[0] = new Ghost(1, 1);
            ghosts[1] = new Ghost(1, 9);
        } else {
            ghosts = new Ghost[1];
            ghosts[0] = new Ghost(1, 1);
        }

        Food[] foods = createFood(board, pacman, ghosts);
        board.setObjects(pacman, ghosts, foods);

        String state = "RUNNING";

        // game loop
        while (state.equals("RUNNING")) {
            showScreen(board, pacman, state);

            System.out.print("Move (W/A/S/D) or Q to quit: ");
            String text = input.nextLine().trim().toUpperCase();

            if (text.length() != 1 || !"WASDQ".contains(text)) {
                continue; // wrong input, ask again
            }

            char key = text.charAt(0);
            if (key == 'Q') {
                state = "QUIT";
                break;
            }

            pacman.move(key, board);

            if (board.isPacmanCaught()) {
                state = "GAME OVER";
                break;
            }

            board.eatFood();
            if (board.allFoodEaten()) {
                state = "YOU WON";
                break;
            }

            for (int i = 0; i < ghosts.length; i++) {
                ghosts[i].move(board);
            }

            if (board.isPacmanCaught()) {
                state = "GAME OVER";
            }
        }

        showScreen(board, pacman, state);
        System.out.println("Thanks for playing!");
        input.close();
    }

    // puts food on every path box except where Pacman and ghosts start
    private static Food[] createFood(GameBoard board, Pacman pacman, Ghost[] ghosts) {
        Food[] temp = new Food[board.getRows() * board.getCols()];
        int count = 0;

        for (int row = 0; row < board.getRows(); row++) {
            for (int col = 0; col < board.getCols(); col++) {
                Position current = new Position(row, col);
                boolean free = !board.isWall(row, col) && !pacman.getPosition().isSame(current);

                for (int i = 0; i < ghosts.length; i++) {
                    if (ghosts[i].getPosition().isSame(current)) {
                        free = false;
                    }
                }

                if (free) {
                    temp[count] = new Food(row, col);
                    count++;
                }
            }
        }

        // copy into an array of the exact size
        Food[] foods = new Food[count];
        for (int i = 0; i < count; i++) {
            foods[i] = temp[i];
        }
        return foods;
    }

    private static void showScreen(GameBoard board, Pacman pacman, String state) {
        // push the old board out of view
        for (int i = 0; i < 30; i++) {
            System.out.println();
        }
        System.out.println("Score: " + pacman.getScore() + "    State: " + state);
        board.display();
    }
}
