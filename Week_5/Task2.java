class engine{
    void start(){
        System.out.println("Engine is Start");
    }
}
class car{
    public car(engine e1) {
        this.e1 = e1;
    }

    private engine e1= new engine();

}
void drive(){
    e1.start();
    System.out.println("Car is Driving");
}
public class Task2 {
    static void main(String[] args) {
        engine e2=new engine();
        car c1 = new car();
        c1.drive(e2);

    }
}
