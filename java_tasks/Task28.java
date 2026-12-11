// Compress a String so that "aaabbc" becomes "a3b2c1". Also write the reverse (decompress) method.
import java.util.Scanner;

public class Task28 {
    static String compress(String s) {
        if (s.length() == 0) return "";
        String res = "";
        int count = 1;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                count++;
            } else {
                res += s.charAt(i - 1) + "" + count;
                count = 1;
            }
        }
        return res;
    }

    static String decompress(String s) {
        String res = "";
        int i = 0;
        while (i < s.length()) {
            char ch = s.charAt(i++);
            int num = 0;
            while (i < s.length() && Character.isDigit(s.charAt(i))) {
                num = num * 10 + (s.charAt(i) - '0');
                i++;
            }
            for (int k = 0; k < num; k++) res += ch;
        }
        return res;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String s = sc.nextLine();
        String c = compress(s);
        System.out.println("Compressed: " + c);
        System.out.println("Decompressed: " + decompress(c));
    }
}
