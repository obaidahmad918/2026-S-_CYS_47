import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task_03 {
    public static void main(String[] args) throws FileNotFoundException {
        File f = new File("Result.csv");
        Scanner sc = new Scanner(f);
        while (sc.hasNextLine()){
            System.out.println(sc.nextLine());
        }
        sc.close();
    }
}
