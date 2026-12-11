import java.util.Scanner;
class marksheet {
    private String roll_no;
    private int[] marks;
    private String[] subjects = {"English", "Maths", "OOP", "DB", "DLD"};
    public marksheet(String roll_no, int[] marks) {
        this.roll_no = roll_no;
        this.marks = marks;
    }
    public String getRoll_no() {
        return roll_no;
    }
    public void setRoll_no(String roll_no) {
        this.roll_no = roll_no;
    }
    public int[] getMarks() {
        return marks;
    }
    public void setMarks(int[] marks) {
        this.marks = marks;
    }
    void printResult() {
        System.out.println("\nResult for Roll No: " + roll_no);
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            System.out.println(subjects[i] + " = " + marks[i] + "/100");
            total += marks[i];
        }
        System.out.println("Total = " + total + "/500");
    }
}
public class Task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("How many students?");
        int n = sc.nextInt();
        for (int s = 0; s < n; s++) {
            sc.nextLine();
            System.out.println("Enter Roll Number of Student " + (s + 1) + ":");
            String roll_no = sc.nextLine();
            int[] m = new int[5];
            for (int i = 0; i < 5; i++){
                System.out.println("Enter marks for " +
                        new String[]{"English", "Maths", "OOP", "DB", "DLD"}[i] + ":");
                m[i] = sc.nextInt();
            }
            marksheet a = new marksheet(roll_no, m);
            a.printResult();
        }
        sc.close();
    }
}
