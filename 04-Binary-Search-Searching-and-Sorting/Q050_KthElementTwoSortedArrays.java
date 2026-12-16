/*
 * Problem   : Kth element of 2 sorted arrays
 * Sheets    : Striver A2Z #107 (Step 4.3: Find Answers by BS in Search Space) · Love Babbar 450 #112 (Searching & Sorting)
 * Practice  : https://takeuforward.org/data-structure/k-th-element-of-two-sorted-arrays/
 *
 * QUESTION
 * Return the k-th smallest element (1-based) of the union of two sorted arrays.
 *
 * APPROACH
 * Like the median: binary-search how many elements c1 come from the smaller array, c2 = k - c1, with c1 in [max(0, k - m), min(k, n)]. Valid when l1 ≤ r2 and l2 ≤ r1; the answer is max(l1, l2).
 *
 * COMPLEXITY: Time O(log min(n, m)), Space O(1)
 *
 * Run: java Q050_KthElementTwoSortedArrays.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q050_KthElementTwoSortedArrays {
    static int kth(int[] a, int[] b, int k) {
        if (a.length > b.length) return kth(b, a, k);
        int n = a.length, m = b.length;
        int lo = Math.max(0, k - m), hi = Math.min(k, n);
        while (lo <= hi) {
            int c1 = (lo + hi) / 2, c2 = k - c1;
            int l1 = c1 > 0 ? a[c1 - 1] : Integer.MIN_VALUE, r1 = c1 < n ? a[c1] : Integer.MAX_VALUE;
            int l2 = c2 > 0 ? b[c2 - 1] : Integer.MIN_VALUE, r2 = c2 < m ? b[c2] : Integer.MAX_VALUE;
            if (l1 <= r2 && l2 <= r1) return Math.max(l1, l2);
            if (l1 > r2) hi = c1 - 1; else lo = c1 + 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        check(kth(new int[]{2, 3, 6, 7, 9}, new int[]{1, 4, 8, 10}, 5), 6);
        check(kth(new int[]{100, 112, 256, 349, 770}, new int[]{72, 86, 113, 119, 265, 445, 892}, 7), 256);
        Random r = new Random(2);
        for (int t = 0; t < 500; t++) {
            int[] a = r.ints(r.nextInt(8), 0, 30).sorted().toArray(), b = r.ints(r.nextInt(8) + 1, 0, 30).sorted().toArray();
            int[] all = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
            int k = r.nextInt(all.length) + 1;
            if (kth(a, b, k) != all[k - 1]) throw new AssertionError();
        }
        System.out.println("  500 random tests match the brute force   [OK]");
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
