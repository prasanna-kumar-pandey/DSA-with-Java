/*
 * Problem   : Implement Merge-sort in-place
 * Sheets    : Love Babbar 450 #124 (Searching & Sorting)
 *
 * QUESTION
 * Implement merge sort whose merge step uses O(1) extra space.
 *
 * APPROACH
 * Merge two adjacent sorted runs in place: when a[j] (right run) is smaller than a[i], shift a[i..j−1] one step right and drop a[j] at i (like insertion). The merge becomes O(n²) in the worst case — the price of O(1) extra space. (A gap/shell-style merge gives O(n log n) per merge.)
 *
 * COMPLEXITY: Time O(n² ) worst for this merge, Space O(log n) recursion
 *
 * Run: java Q038_InPlaceMergeSort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q038_InPlaceMergeSort {
    static void merge(int[] a, int l, int mid, int r) {
        int i = l, j = mid + 1;
        if (a[mid] <= a[j]) return;
        while (i <= mid && j <= r) {
            if (a[i] <= a[j]) i++;
            else {
                int v = a[j];
                for (int k = j; k > i; k--) a[k] = a[k - 1];
                a[i] = v;
                i++; mid++; j++;
            }
        }
    }

    static void sort(int[] a, int l, int r) {
        if (l >= r) return;
        int mid = (l + r) / 2;
        sort(a, l, mid);
        sort(a, mid + 1, r);
        merge(a, l, mid, r);
    }

    public static void main(String[] args) {
        int[] a = {12, 11, 13, 5, 6, 7};
        sort(a, 0, a.length - 1);
        check(a, new int[]{5, 6, 7, 11, 12, 13});
        Random r = new Random(12);
        for (int t = 0; t < 200; t++) {
            int[] b = r.ints(r.nextInt(40), -50, 50).toArray(), c = b.clone();
            sort(b, 0, b.length - 1);
            Arrays.sort(c);
            if (!Arrays.equals(b, c)) throw new AssertionError();
        }
        System.out.println("  200 random arrays sorted correctly   [OK]");
    }

    // ===== test helper: prints each result and stops with an error if an answer is wrong =====
    static void check(Object got, Object expected) {
        String g = show(got), e = show(expected);
        if (!g.equals(e)) throw new AssertionError("expected " + e + " but got " + g);
        System.out.println("  -> " + g + "   [OK]");
    }
    static void checkNear(double got, double expected) {
        if (Math.abs(got - expected) > 1e-6 * Math.max(1, Math.abs(expected))) throw new AssertionError("expected " + expected + " but got " + got);
        System.out.println("  -> " + got + "   [OK]");
    }
    static String show(Object o) {
        if (o == null) return "null";
        if (o instanceof int[] a) return Arrays.toString(a);
        if (o instanceof long[] a) return Arrays.toString(a);
        if (o instanceof double[] a) return Arrays.toString(a);
        if (o instanceof char[] a) return Arrays.toString(a);
        if (o instanceof boolean[] a) return Arrays.toString(a);
        if (o instanceof Object[] a) return Arrays.deepToString(a);
        return String.valueOf(o);
    }
}
