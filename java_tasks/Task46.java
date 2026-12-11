// Find the contiguous subarray with the maximum sum (Kadane's algorithm). Print the sum with the start and end indices, and make sure an all-negative array works.
public class Task46 {
    static void kadane(int[] a) {
        int best = a[0], cur = a[0];
        int start = 0, end = 0, tempStart = 0;
        for (int i = 1; i < a.length; i++) {
            if (a[i] > cur + a[i]) {
                cur = a[i];
                tempStart = i;
            } else {
                cur = cur + a[i];
            }
            if (cur > best) {
                best = cur;
                start = tempStart;
                end = i;
            }
        }
        System.out.println("Max sum = " + best + ", from index " + start + " to " + end);
    }

    public static void main(String[] args) {
        kadane(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4});
        kadane(new int[]{-8, -3, -6, -2, -5});
        kadane(new int[]{5});
        kadane(new int[]{1, 2, 3, 4});
    }
}
