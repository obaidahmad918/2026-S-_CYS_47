// Write an iterative binary search that also returns the number of steps taken. Then modify it to return the first occurrence in an array containing duplicates.
public class Task35 {
    static int steps;

    static int search(int[] a, int key) {
        int lo = 0, hi = a.length - 1;
        steps = 0;
        while (lo <= hi) {
            steps++;
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == key) return mid;
            if (a[mid] < key) lo = mid + 1;
            else hi = mid - 1;
        }
        return -1;
    }

    static int searchFirst(int[] a, int key) {
        int lo = 0, hi = a.length - 1, ans = -1;
        steps = 0;
        while (lo <= hi) {
            steps++;
            int mid = lo + (hi - lo) / 2;
            if (a[mid] == key) {
                ans = mid;
                hi = mid - 1;
            } else if (a[mid] < key) {
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 9, 11, 13, 15};
        int idx = search(a, 11);
        System.out.println("Found 11 at index " + idx + " in " + steps + " steps");
        idx = search(a, 4);
        System.out.println("Search for 4 gave " + idx + " after " + steps + " steps");

        int[] d = {2, 4, 4, 4, 4, 6, 8, 8, 10};
        idx = search(d, 4);
        System.out.println("Plain search for 4 returned index " + idx);
        idx = searchFirst(d, 4);
        System.out.println("First occurrence of 4 is at index " + idx + " (" + steps + " steps)");
    }
}
