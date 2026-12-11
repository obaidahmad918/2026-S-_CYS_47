// Create a class Counter that tracks how many objects have been created (static) and how many times each object has been incremented (instance). Create 3 objects, increment them different numbers of times, and print both kinds of counts.
class Counter {
    static int objects = 0;
    int count = 0;

    Counter() {
        objects++;
    }

    void increment() {
        count++;
    }
}

public class Task8 {
    public static void main(String[] args) {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        for (int i = 0; i < 2; i++) c1.increment();
        for (int i = 0; i < 5; i++) c2.increment();
        for (int i = 0; i < 9; i++) c3.increment();

        System.out.println("Objects created: " + Counter.objects);
        System.out.println("c1 incremented " + c1.count + " times");
        System.out.println("c2 incremented " + c2.count + " times");
        System.out.println("c3 incremented " + c3.count + " times");
    }
}
