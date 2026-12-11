// Create a Student class with a name and an array of marks, and methods average() and grade(). Store 3 students in an array and print the topper.
class Student {
    String name;
    int[] marks;

    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }

    double average() {
        int sum = 0;
        for (int m : marks) sum += m;
        return (double) sum / marks.length;
    }

    char grade() {
        double avg = average();
        if (avg >= 85) return 'A';
        if (avg >= 70) return 'B';
        if (avg >= 55) return 'C';
        if (avg >= 40) return 'D';
        return 'F';
    }
}

public class Task17 {
    public static void main(String[] args) {
        Student[] list = new Student[3];
        list[0] = new Student("Ali", new int[]{78, 85, 90});
        list[1] = new Student("Sara", new int[]{92, 88, 95});
        list[2] = new Student("Usman", new int[]{60, 55, 72});

        Student top = list[0];
        for (Student s : list) {
            System.out.println(s.name + " average=" + s.average() + " grade=" + s.grade());
            if (s.average() > top.average()) top = s;
        }
        System.out.println("Topper: " + top.name);
    }
}
