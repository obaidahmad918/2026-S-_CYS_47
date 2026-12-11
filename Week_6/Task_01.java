class ToString{
    String name = "Saad";
    int roll_no = 34;
    int age = 18;

    @Override
    public String toString() {
        return "ToString{" +
                "name='" + name + '\'' +
                ", roll no=" + roll_no +
                ", age=" + age +
                '}';
    }
}
public class Task_01 {
    public static void main(String[] args) {
        ToString ts = new ToString();
        System.out.println(ts);
    }
}
