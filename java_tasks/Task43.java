// Implement a Singleton class with lazy initialization. Prove that only one instance exists by calling it 5 times, then make it thread-safe.
class LazySingleton {
    private static LazySingleton instance;

    private LazySingleton() {
        System.out.println("LazySingleton object created");
    }

    static LazySingleton getInstance() {
        if (instance == null) {
            instance = new LazySingleton();
        }
        return instance;
    }
}

class SafeSingleton {
    private static volatile SafeSingleton instance;

    private SafeSingleton() {
        System.out.println("SafeSingleton object created");
    }

    static SafeSingleton getInstance() {
        if (instance == null) {
            synchronized (SafeSingleton.class) {
                if (instance == null) {
                    instance = new SafeSingleton();
                }
            }
        }
        return instance;
    }
}

public class Task43 {
    public static void main(String[] args) throws InterruptedException {
        LazySingleton first = LazySingleton.getInstance();
        for (int i = 1; i <= 5; i++) {
            LazySingleton s = LazySingleton.getInstance();
            System.out.println("Call " + i + ": same instance = " + (s == first) + ", hash = " + s.hashCode());
        }

        Thread[] t = new Thread[5];
        for (int i = 0; i < t.length; i++) {
            t[i] = new Thread(() -> {
                SafeSingleton s = SafeSingleton.getInstance();
                System.out.println(Thread.currentThread().getName() + " got hash " + s.hashCode());
            });
        }
        for (Thread th : t) th.start();
        for (Thread th : t) th.join();
    }
}
