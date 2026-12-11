import java.io.*;
import java.io.IOException;
import java.util.Scanner;

public class Task_02 {
    public static void main(String[] args) throws IOException {
        Scanner sc = new Scanner(System.in);
        FileWriter fw = new FileWriter("Result.csv");
        fw.write("Student name, Roll no, Obtained Marks, Total marks, Percentage, Grade, Status\n");
        System.out.println("Enter number of students: ");
        int no_of_stud = sc.nextInt();
        for (int i = 1; i <= no_of_stud; i++){
            System.out.println("Enter name: ");
            String name = sc.next();
            sc.nextLine();
            System.out.println("Enter Roll no: ");
            int rollno = sc.nextInt();
            System.out.println("Enter Obtained marks: ");
            double obmarks =  sc.nextDouble();
            System.out.println("Enter total marks: ");
            double totalmarks = sc.nextDouble();
            double per = (obmarks/totalmarks) * 100;
            System.out.println("Percentage: "+per);
            String grade;
            if (per >= 90){
                grade = "A";
                System.out.println("Grade: "+grade);
            }
            else if (per >= 80) {
                grade = "B";
                System.out.println("Grade: "+grade);
            }
            else if (per >= 70) {
                grade = "C";
                System.out.println("Grade: "+grade);
            }
            else if (per >= 60) {
                grade = "D";
                System.out.println("Grade: "+grade);
            }
            else if (per >= 50) {
                grade = "E";
                System.out.println("Grade: "+grade);
            }
            else {
                grade = "F";
                System.out.println("Grade: "+grade);
            }
            String status;
            if (per > 50){
                status = "FAIL";
                System.out.println("Status: "+status);
            }
            else {
                status = "PASS";
                System.out.println("Status: "+status);
            }
            fw.write(name+","+rollno+","+obmarks+","+totalmarks+","+per+","+grade+","+status+"\n");
        }
        fw.close();
    }
}