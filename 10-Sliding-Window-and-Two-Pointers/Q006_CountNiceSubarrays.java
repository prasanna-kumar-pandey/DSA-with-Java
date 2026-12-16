/*
 * Problem   : Count number of nice subarrays
 * Sheets    : Striver A2Z #234 (Step 10.1: Medium Problems)
 * Practice  : https://leetcode.com/problems/count-number-of-nice-subarrays/
 *
 * QUESTION
 * Count subarrays containing exactly k odd numbers.
 *
 * APPROACH
 * Map each number to 1 if odd else 0 — it becomes "binary subarrays with sum k": atMost(k) − atMost(k − 1).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q006_CountNiceSubarrays.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_CountNiceSubarrays {
    static int atMost(int[] a, int k) {
        if (k < 0) return 0;
        int l = 0, odd = 0, count = 0;
        for (int r = 0; r < a.length; r++) {
            odd += a[r] & 1;
            while (odd > k) odd -= a[l++] & 1;
            count += r - l + 1;
        }
        return count;
    }

    static int numberOfSubarrays(int[] a, int k) { return atMost(a, k) - atMost(a, k - 1); }

    public static void main(String[] args) {
        check(numberOfSubarrays(new int[]{1, 1, 2, 1, 1}, 3), 2);
        check(numberOfSubarrays(new int[]{2, 4, 6}, 1), 0);
        check(numberOfSubarrays(new int[]{2, 2, 2, 1, 2, 2, 1, 2, 2, 2}, 2), 16);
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
