class room{
    String name;

    public room(String name) {
        this.name = name;
    }

    void ABC(){
        System.out.println("SAAD");
    }
}
class house{
    room r = new room("Saad Raza");

    void print(){
         System.out.println(r.name);
     }

}
public class Task_03 {
    public static void main(String[] args) {
        house h1 = new house();
        h1.print();
        h1.r.ABC();
    }
}
