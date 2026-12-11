// Build a mini library system with Book, Member and Library classes. A member can borrow at most 3 books, and an already issued book cannot be borrowed again. Simulate borrow and return operations and print the status after each.
class Book {
    int id;
    String title;
    boolean issued = false;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
    }
}

class Member {
    String name;
    Book[] borrowed = new Book[3];
    int count = 0;

    Member(String name) {
        this.name = name;
    }
}

class Library {
    Book[] books;
    int size = 0;

    Library(int capacity) {
        books = new Book[capacity];
    }

    void addBook(Book b) {
        books[size++] = b;
    }

    Book find(int id) {
        for (int i = 0; i < size; i++) {
            if (books[i].id == id) return books[i];
        }
        return null;
    }

    void borrow(Member m, int id) {
        Book b = find(id);
        if (b == null) {
            System.out.println("Book " + id + " does not exist");
        } else if (b.issued) {
            System.out.println(m.name + " cannot borrow '" + b.title + "', already issued");
        } else if (m.count == 3) {
            System.out.println(m.name + " already has 3 books");
        } else {
            b.issued = true;
            m.borrowed[m.count++] = b;
            System.out.println(m.name + " borrowed '" + b.title + "'");
        }
        status(m);
    }

    void giveBack(Member m, int id) {
        int pos = -1;
        for (int i = 0; i < m.count; i++) {
            if (m.borrowed[i].id == id) pos = i;
        }
        if (pos == -1) {
            System.out.println(m.name + " does not have book " + id);
        } else {
            Book b = m.borrowed[pos];
            b.issued = false;
            for (int i = pos; i < m.count - 1; i++) m.borrowed[i] = m.borrowed[i + 1];
            m.borrowed[--m.count] = null;
            System.out.println(m.name + " returned '" + b.title + "'");
        }
        status(m);
    }

    void status(Member m) {
        System.out.print("  " + m.name + " has " + m.count + " book(s):");
        for (int i = 0; i < m.count; i++) System.out.print(" [" + m.borrowed[i].title + "]");
        System.out.println();
        System.out.print("  Available:");
        for (int i = 0; i < size; i++) {
            if (!books[i].issued) System.out.print(" [" + books[i].title + "]");
        }
        System.out.println();
        System.out.println();
    }
}

public class Task49 {
    public static void main(String[] args) {
        Library lib = new Library(10);
        lib.addBook(new Book(1, "Java Basics"));
        lib.addBook(new Book(2, "Data Structures"));
        lib.addBook(new Book(3, "Algorithms"));
        lib.addBook(new Book(4, "Databases"));
        lib.addBook(new Book(5, "Networks"));

        Member ali = new Member("Ali");
        Member sara = new Member("Sara");

        lib.borrow(ali, 1);
        lib.borrow(ali, 2);
        lib.borrow(sara, 1);
        lib.borrow(ali, 3);
        lib.borrow(ali, 4);
        lib.giveBack(ali, 2);
        lib.borrow(ali, 4);
        lib.borrow(sara, 2);
        lib.giveBack(sara, 5);
        lib.borrow(sara, 9);
    }
}
