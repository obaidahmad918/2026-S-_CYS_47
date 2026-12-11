class student{
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public student(String name, int age) {
        this.name = name;
        this.age = age;
    }
    private String name;
    private int age;
}
public class Task2 {
    static void main(String[] args) {
        student a=new student("Hafiz Obaid ur Rehman Ahmad",18);
        System.out.println(a.getName());
        System.out.println(a.getAge());
    }
}
