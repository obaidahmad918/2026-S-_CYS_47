// Create an abstract class Shape with an abstract method area(). Extend it with Circle and Triangle. Store mixed objects in a Shape array and print the total area using polymorphism.
abstract class Shape {
    abstract double area();
}

class Circle extends Shape {
    double r;

    Circle(double r) {
        this.r = r;
    }

    double area() {
        return Math.PI * r * r;
    }
}

class Triangle extends Shape {
    double base, height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    double area() {
        return 0.5 * base * height;
    }
}

public class Task20 {
    public static void main(String[] args) {
        Shape[] shapes = {new Circle(3), new Triangle(4, 5), new Circle(1.5), new Triangle(6, 2)};
        double total = 0;
        for (Shape s : shapes) {
            System.out.printf("%s area = %.2f%n", s.getClass().getSimpleName(), s.area());
            total += s.area();
        }
        System.out.printf("Total area = %.2f%n", total);
    }
}
