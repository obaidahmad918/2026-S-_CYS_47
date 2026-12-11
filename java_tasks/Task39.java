// Implement a singly linked list from scratch (Node class plus LinkedList class) with insertAtEnd, deleteByValue and an iterative reverse. Print the list before and after reversing.
class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

class LinkedList {
    Node head;

    void insertAtEnd(int val) {
        Node n = new Node(val);
        if (head == null) {
            head = n;
            return;
        }
        Node cur = head;
        while (cur.next != null) cur = cur.next;
        cur.next = n;
    }

    boolean deleteByValue(int val) {
        if (head == null) return false;
        if (head.data == val) {
            head = head.next;
            return true;
        }
        Node cur = head;
        while (cur.next != null && cur.next.data != val) cur = cur.next;
        if (cur.next == null) return false;
        cur.next = cur.next.next;
        return true;
    }

    void reverse() {
        Node prev = null, cur = head;
        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        head = prev;
    }

    void print() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.data);
            if (cur.next != null) System.out.print(" -> ");
            cur = cur.next;
        }
        System.out.println();
    }
}

public class Task39 {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.insertAtEnd(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtEnd(40);
        System.out.print("Original: ");
        list.print();

        System.out.println("Delete 20: " + list.deleteByValue(20));
        System.out.println("Delete 99: " + list.deleteByValue(99));
        System.out.print("After delete: ");
        list.print();

        list.reverse();
        System.out.print("Reversed: ");
        list.print();
    }
}
