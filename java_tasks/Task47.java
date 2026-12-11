// Create a generic class Pair<K, V> and a generic method max() that works on any array of Comparable objects. Test it with Integer, String and a custom Student class that implements Comparable.
class Pair<K, V> {
    private K key;
    private V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    K getKey() {
        return key;
    }

    V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return "(" + key + ", " + value + ")";
    }
}

class Student implements Comparable<Student> {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(marks, other.marks);
    }

    @Override
    public String toString() {
        return name + " (" + marks + ")";
    }
}

public class Task47 {
    static <T extends Comparable<T>> T max(T[] arr) {
        T best = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(best) > 0) best = arr[i];
        }
        return best;
    }

    public static void main(String[] args) {
        Pair<String, Integer> p = new Pair<>("age", 21);
        System.out.println("Pair: " + p + ", key=" + p.getKey() + ", value=" + p.getValue());

        Integer[] nums = {4, 19, 7, 2};
        String[] words = {"pear", "apple", "zebra", "mango"};
        Student[] studs = {new Student("Ali", 72), new Student("Sara", 91), new Student("Usman", 65)};

        System.out.println("Max Integer: " + max(nums));
        System.out.println("Max String: " + max(words));
        System.out.println("Max Student: " + max(studs));
    }
}
