class book{
    String name;

    public book(String name) {
        this.name = name;
    }

    void abc(){
        System.out.println("Hafiz Obaid ur Rehman Ahmad");
    }
}
class library{
    book b;

    public library(book b) {
        this.b = b;
    }

    void display(){
        System.out.println(b.name);
    }

    void cdf(){
        System.out.println("2026(S)-CYS-47");
    }
}
public class Task_01 {
    public static void main(String[] args) {
        book b1 = new book("Java");
        library l1 = new library(b1);
        l1.display();
        b1.abc();
        l1.cdf();
    }
}
