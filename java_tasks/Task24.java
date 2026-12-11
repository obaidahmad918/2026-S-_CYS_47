// Create a Point class with a method distanceTo(Point p). Read three points and decide whether they form a right-angled triangle.
import java.util.Scanner;

class Point {
    double x, y;

    Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double distanceTo(Point p) {
        double dx = x - p.x;
        double dy = y - p.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

public class Task24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Point[] p = new Point[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Point " + (i + 1) + " (x y): ");
            p[i] = new Point(sc.nextDouble(), sc.nextDouble());
        }
        double a = p[0].distanceTo(p[1]);
        double b = p[1].distanceTo(p[2]);
        double c = p[2].distanceTo(p[0]);

        if (a == 0 || b == 0 || c == 0) {
            System.out.println("Not a triangle, two points are the same");
            return;
        }
        double a2 = a * a, b2 = b * b, c2 = c * c;
        double eps = 1e-9;
        boolean right = Math.abs(a2 + b2 - c2) < eps || Math.abs(b2 + c2 - a2) < eps || Math.abs(a2 + c2 - b2) < eps;
        System.out.println(right ? "Right-angled triangle" : "Not a right-angled triangle");
    }
}
