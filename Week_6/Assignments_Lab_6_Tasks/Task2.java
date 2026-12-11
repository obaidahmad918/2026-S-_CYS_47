import java.util.Random;
import java.util.Scanner;

class Field {
    private int[][] obstacles;

    public Field(int[][] obstacles) {
        this.obstacles = obstacles;
    }

    public boolean isBlocked(int x, int y) {
        for (int i = 0; i < obstacles.length; i++) {
            if (obstacles[i][0] == x && obstacles[i][1] == y) {
                return true;
            }
        }
        return false;
    }
}

class DirectedWalker {
    private String name;
    private int x;
    private int y;
    private Field field;

    public DirectedWalker(String name, Field field) {
        this.name = name;
        this.field = field;
        x = 0;
        y = 0;
    }

    public void move(char command) {
        int newX = x;
        int newY = y;

        if (command == '^') {
            newY = y + 1;
        } else if (command == 'v') {
            newY = y - 1;
        } else if (command == '>') {
            newX = x + 1;
        } else if (command == '<') {
            newX = x - 1;
        } else {
            System.out.println("Wrong command");
            return;
        }

        if (field.isBlocked(newX, newY)) {
            System.out.println(name + " encounters hurdle at [" + newX + ":" + newY + "]");
        } else {
            x = newX;
            y = newY;
        }
    }

    public void showLocation() {
        System.out.println(name + " is at = " + x + " : " + y);
    }
}

class RandomWalker {
    private String name;
    private int x;
    private int y;
    private Field field;
    private Random random;

    public RandomWalker(String name, Field field) {
        this.name = name;
        this.field = field;
        random = new Random();
        x = 0;
        y = 0;
    }

    public void move() {
        int newX = x;
        int newY = y;
        int choice = random.nextInt(4);

        if (choice == 0) {
            newY = y + 1;
        } else if (choice == 1) {
            newY = y - 1;
        } else if (choice == 2) {
            newX = x + 1;
        } else {
            newX = x - 1;
        }

        if (field.isBlocked(newX, newY)) {
            System.out.println(name + " encounters hurdle at [" + newX + ":" + newY + "]");
        } else {
            x = newX;
            y = newY;
        }
    }

    public void showLocation() {
        System.out.println(name + " is at = " + x + " : " + y);
    }
}

public class Task2 {
    public static void main(String[] args) {
        int[][] obstacles = { {1, 2}, {2, 0}, {-1, 1}, {0, -3} };
        Field field = new Field(obstacles);

        DirectedWalker ali = new DirectedWalker("Ali", field);
        RandomWalker hassan = new RandomWalker("Hassan", field);

        Scanner input = new Scanner(System.in);

        System.out.println("Starting: Ali's Location is = 0 : 0 Hassan's Location is = 0 : 0");
        System.out.println("Hassan has Random Movement, Ali follows order");
        System.out.println("Use ^ v < > to move, q to quit");

        while (true) {
            System.out.print("Ali: Where should i go now: ");
            char command = input.next().charAt(0);

            if (command == 'q') {
                break;
            }

            ali.move(command);
            ali.showLocation();

            hassan.move();
            hassan.showLocation();
        }

        System.out.println("Walk finished");
    }
}