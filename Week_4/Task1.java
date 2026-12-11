class s{
    public String getName1() {
        return Name1;
    }

    public void setName1(String name1) {
        Name1 = name1;
    }

    public String getName2() {
        return Name2;
    }

    public void setName2(String name2) {
        Name2 = name2;
    }

    public int getRoll_no1() {
        return roll_no1;
    }

    public void setRoll_no1(int roll_no1) {
        this.roll_no1 = roll_no1;
    }

    public int getRoll_no2() {
        return roll_no2;
    }

    public void setRoll_no2(int roll_no2) {
        this.roll_no2 = roll_no2;
    }

    private String Name1;
private String Name2;
private int roll_no1;
private int roll_no2;
}
public class Task1{
    static void main(String[] args) {
        s a= new s();
        a.setName1("Hafiz Obaid ur Rehman Ahmad");
        a.setName2("Obaid ");
        System.out.println(a.getName1());
        System.out.println(a.getName2());
        s b=new s();
        b.setRoll_no1(47);
        b.setRoll_no2(47);
        System.out.println(b.getRoll_no1());
        System.out.println(b.getRoll_no2());
    }
}
