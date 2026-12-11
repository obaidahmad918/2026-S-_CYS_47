class teacher{
    String name;

    public teacher(String name) {
        this.name = name;
    }
}
class department{
    teacher t;

    public department(teacher t) {
        this.t = t;
    }

    void show(){
        System.out.println(t.name);
    }
}
public class Task_02 {
    public static void main(String[] args) {
    teacher t1 = new teacher("Sir Mubashir");
    department d1 = new department(t1);
    d1.show();
    }
}
