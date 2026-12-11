class dayType {

    private String day;
    private String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};

    public dayType(String day) {
        this.day = day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public void printDay() {
        System.out.println("Day is: " + day);
    }

    public String getDay() {
        return day;
    }

    private int findIndex() {
        for (int i = 0; i < days.length; i++) {
            if (days[i].equalsIgnoreCase(day)) {
                return i;
            }
        }
        return -1;
    }

    public String nextDay() {
        int i = findIndex();
        if (i == -1) {
            return "Invalid day";
        }
        return days[(i + 1) % 7];
    }

    public String previousDay() {
        int i = findIndex();
        if (i == -1) {
            return "Invalid day";
        }
        return days[(i + 6) % 7];
    }

    public String calculateDay(int add) {
        int i = findIndex();
        if (i == -1) {
            return "Invalid day";
        }
        int newIndex = ((i + add) % 7 + 7) % 7;
        return days[newIndex];
    }
}

public class Task1 {
    public static void main(String[] args) {
        dayType d = new dayType("Mon");

        d.printDay();
        System.out.println("Next day: " + d.nextDay());
        System.out.println("Previous day: " + d.previousDay());
        System.out.println("Mon + 4 days = " + d.calculateDay(4));

        d.setDay("Tue");
        d.printDay();
        System.out.println("Current day (getDay): " + d.getDay());
        System.out.println("Tue + 13 days = " + d.calculateDay(13));
    }
}
