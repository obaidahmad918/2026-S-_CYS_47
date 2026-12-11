// Merge two sorted int arrays into one sorted array in O(n + m) time without calling any sort method.
public class Task42 {
    static int[] merge(int[] a, int[] b) {
        int[] res = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) res[k++] = a[i++];
            else res[k++] = b[j++];
        }
        while (i < a.length) res[k++] = a[i++];
        while (j < b.length) res[k++] = b[j++];
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1, 4, 7, 10, 10};
        int[] b = {2, 3, 7, 12};
        int[] r = merge(a, b);
        for (int x : r) System.out.print(x + " ");
        System.out.println();

        int[] e = {};
        r = merge(e, b);
        for (int x : r) System.out.print(x + " ");
        System.out.println();
    }
}
