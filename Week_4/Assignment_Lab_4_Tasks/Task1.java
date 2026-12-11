class JTime {
    private int hour;
    private int minute;
    private int second;

    JTime() {
        hour = 0;
        minute = 0;
        second = 0;
    }

    JTime(int h, int m, int s) {
        hour = h;
        minute = m;
        second = s;
    }

    JTime(int totalSeconds) {
        hour = totalSeconds / 3600;
        totalSeconds = totalSeconds % 3600;
        minute = totalSeconds / 60;
        second = totalSeconds % 60;
    }

    int getHour() {
        return hour;
    }

    int getMinute() {
        return minute;
    }

    int getSecond() {
        return second;
    }

    void setHour(int h) {
        hour = h;
    }

    void setMinute(int m) {
        minute = m;
    }

    void setSecond(int s) {
        second = s;
    }

    // convert time to seconds
    int toSeconds() {
        return hour * 3600 + minute * 60 + second;
    }

    // part a
    int elapsedSeconds(JTime t) {
        int diff = t.toSeconds() - toSeconds();
        if (diff < 0) {
            diff = diff * -1;
        }
        return diff;
    }

    // part b
    JTime elapsedTime(JTime t) {
        int diff = elapsedSeconds(t);
        JTime result = new JTime(diff);
        return result;
    }

    void print() {
        System.out.println(hour + ":" + minute + ":" + second);
    }
}

public class Task1 {
    public static void main(String[] args) {
        JTime t1 = new JTime(2, 30, 15);
        JTime t2 = new JTime(5, 45, 50);

        System.out.print("First time: ");
        t1.print();
        System.out.print("Second time: ");
        t2.print();

        System.out.println("Seconds between them: " + t1.elapsedSeconds(t2));

        JTime t3 = t1.elapsedTime(t2);
        System.out.print("Time between them: ");
        t3.print();

        // testing the new constructor
        JTime t4 = new JTime(45296);
        System.out.print("Time from 45296 seconds: ");
        t4.print();
    }
}
