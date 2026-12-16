/*
 * Problem   : Maximum sum of pairs with specific difference
 * Sheets    : Love Babbar 450 #404 (Dynamic Programming)
 *
 * QUESTION
 * Form disjoint pairs whose two elements differ by less than K and maximise the total sum of all paired elements.
 *
 * APPROACH
 * Sort. Greedy from the largest end: if a[i] − a[i−1] < K pair them (they are the largest available, pairing them never hurts) and skip both; otherwise skip a[i].
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q032_MaxSumPairsDifferenceK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_MaxSumPairsDifferenceK {
    static long maxSumPairWithDifferenceLessThanK(int[] arr, int k) {
        int[] a = arr.clone();
        Arrays.sort(a);
        long sum = 0;
        for (int i = a.length - 1; i > 0; ) {
            if (a[i] - a[i - 1] < k) { sum += a[i] + a[i - 1]; i -= 2; } else i--;
        }
        return sum;
    }

    public static void main(String[] args) {
        check(maxSumPairWithDifferenceLessThanK(new int[]{3, 5, 10, 15, 17, 12, 9}, 4), 62L);
        check(maxSumPairWithDifferenceLessThanK(new int[]{5, 15, 10, 300}, 12), 25L);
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
