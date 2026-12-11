// Create a class Rectangle with width and height, a constructor, and methods area(), perimeter() and isSquare(). Create two objects and print the one with the larger area.
class Rectangle {
    int width, height;

    Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    int area() {
        return width * height;
    }

    int perimeter() {
        return 2 * (width + height);
    }

    boolean isSquare() {
        return width == height;
    }

    void show() {
        System.out.println(width + " x " + height + " area=" + area() + " perimeter=" + perimeter() + " square=" + isSquare());
    }
}

public class Task4 {
    public static void main(String[] args) {
        Rectangle r1 = new Rectangle(5, 8);
        Rectangle r2 = new Rectangle(6, 6);
        r1.show();
        r2.show();
        if (r1.area() > r2.area()) {
            System.out.println("r1 has the larger area");
        } else if (r2.area() > r1.area()) {
            System.out.println("r2 has the larger area");
        } else {
            System.out.println("Both areas are equal");
        }
    }
}
