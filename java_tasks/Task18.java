// Check whether two Strings are anagrams without using any sorting method.
import java.util.Scanner;

public class Task18 {
    static boolean isAnagram(String a, String b) {
        a = a.toLowerCase();
        b = b.toLowerCase();
        if (a.length() != b.length()) return false;
        int[] count = new int[65536];
        for (int i = 0; i < a.length(); i++) {
            count[a.charAt(i)]++;
            count[b.charAt(i)]--;
        }
        for (int c : count) {
            if (c != 0) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("First string: ");
        String a = sc.nextLine();
        System.out.print("Second string: ");
        String b = sc.nextLine();
        System.out.println(isAnagram(a, b) ? "Anagrams" : "Not anagrams");
    }
}
