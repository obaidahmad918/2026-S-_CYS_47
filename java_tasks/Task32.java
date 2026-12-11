// Build a Stack class using an array with push, pop, peek and isEmpty, handling overflow and underflow. Use it to check whether a String of (), {} and [] brackets is balanced.
import java.util.Scanner;

class Stack {
    private char[] data;
    private int top = -1;

    Stack(int size) {
        data = new char[size];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == data.length - 1;
    }

    void push(char c) {
        if (isFull()) {
            System.out.println("Stack overflow");
            return;
        }
        data[++top] = c;
    }

    char pop() {
        if (isEmpty()) {
            System.out.println("Stack underflow");
            return '\0';
        }
        return data[top--];
    }

    char peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return '\0';
        }
        return data[top];
    }
}

public class Task32 {
    static boolean balanced(String s) {
        Stack st = new Stack(s.length() + 1);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                st.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (st.isEmpty()) return false;
                char open = st.pop();
                if ((c == ')' && open != '(') || (c == '}' && open != '{') || (c == ']' && open != '[')) {
                    return false;
                }
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter brackets: ");
        String s = sc.nextLine();
        System.out.println(balanced(s) ? "Balanced" : "Not balanced");
    }
}
