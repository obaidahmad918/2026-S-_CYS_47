class Counter {
    private int value;
    private int limit;

    public Counter(int limit) {
        this.limit = limit;
        this.value = 0;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        if (value >= 0 && value < limit) {
            this.value = value;
        } else {
            System.out.println("Invalid value: " + value);
        }
    }

    public boolean increment() {
        value++;
        if (value == limit) {
            value = 0;
            return true;
        }
        return false;
    }

    public void reset() {
        value = 0;
    }

    public String toString() {
        if (value < 10) {
            return "0" + value;
        }
        return "" + value;
    }
}

class DigitalTimer {
    private Counter hours;
    private Counter minutes;

    public DigitalTimer() {
        hours = new Counter(24);
        minutes = new Counter(60);
    }

    public DigitalTimer(int hours, int minutes) {
        this.hours = new Counter(24);
        this.minutes = new Counter(60);
        set(hours, minutes);
    }

    public String toString() {
        return hours + ":" + minutes;
    }

    public void tick() {
        boolean wrapped = minutes.increment();
        if (wrapped) {
            hours.increment();
        }
    }

    public void set(int hours, int minutes) {
        if (hours >= 0 && hours <= 23 && minutes >= 0 && minutes <= 59) {
            this.hours.setValue(hours);
            this.minutes.setValue(minutes);
        } else {
            System.out.println("Invalid time: " + hours + ":" + minutes);
        }
    }
}

public class Task1 {
    public static void main(String[] args) {
        DigitalTimer t1 = new DigitalTimer();
        System.out.println("Timer 1: " + t1);

        DigitalTimer t2 = new DigitalTimer(23, 58);
        System.out.println("Timer 2: " + t2);

        t2.tick();
        System.out.println("After tick: " + t2);

        t2.tick();
        System.out.println("After tick: " + t2);

        t1.set(9, 5);
        System.out.println("Timer 1 after set: " + t1);

        t1.set(25, 10);
        System.out.println("Timer 1 now: " + t1);

        t1.set(10, 75);
        System.out.println("Timer 1 now: " + t1);

        for (int i = 0; i < 60; i++) {
            t1.tick();
        }
        System.out.println("Timer 1 after 60 ticks: " + t1);
    }
}
