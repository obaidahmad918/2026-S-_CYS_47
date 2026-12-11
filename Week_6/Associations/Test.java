package Association;

public class Test {
    public static void main(String[] args) {
        Student s2 = new Student();
        Teacher t = new Teacher();
        t.s1 = s2;
        t.display();

        Cars C1 = new Cars();
        Brand B = new Brand();
        B.c = C1;
        B.show();

    }
}