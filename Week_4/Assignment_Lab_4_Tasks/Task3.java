import java.util.Random;
import java.util.Scanner;

class Person {
    String name;
    int x;
    int y;

    Person(String n) {
        name = n;
        x = 0;
        y = 0;
    }
    boolean isHurdle(int a, int b) {
        if (a == 1 && b == 2) {
            return true;
        }
        if (a == -1 && b == 1) {
            return true;
        }
        if (a == 2 && b == 0) {
            return true;
        }
        if (a == 0 && b == -3) {
            return true;
        }
        return false;
    }

    void move(int dx, int dy) {
        int newX = x + dx;
        int newY = y + dy;

        if (isHurdle(newX, newY)) {
            System.out.println(name + " encounters hurdle at (" + newX + ":" + newY + ")");
        } else {
            x = newX;
            y = newY;
        }
    }

    void show() {
        System.out.println(name + " is at = (" + x + " : " + y + ")");
    }
}

public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        Person ali = new Person("Ali");
        Person hasan = new Person("Hasan");

        System.out.println("Starting: Ali's Location is = (0 : 0) Hasan's Location is = (0 : 0)");
        System.out.println("Hasan has Random Movement, Ali follows order");
        System.out.println("(use ^ v < > and q to quit)");

        String move = "";
        while (!move.equals("q")) {
            System.out.print("Ali: Where should i go now: ");
            move = sc.next();

            if (move.equals("^")) {
                ali.move(0, 1);
            } else if (move.equals("v")) {
                ali.move(0, -1);
            } else if (move.equals("<")) {
                ali.move(-1, 0);
            } else if (move.equals(">")) {
                ali.move(1, 0);
            } else if (move.equals("q")) {
                break;
            } else {
                System.out.println("Wrong input");
                continue;
            }
            ali.show();

            // hasan moves randomly
            int num = r.nextInt(4);
            if (num == 0) {
                hasan.move(0, 1);
            } else if (num == 1) {
                hasan.move(0, -1);
            } else if (num == 2) {
                hasan.move(-1, 0);
            } else {
                hasan.move(1, 0);
            }
            hasan.show();
        }
    }
}
