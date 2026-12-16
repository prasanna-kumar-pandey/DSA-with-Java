/*
 * Problem   : Longest subarray with given sum(Positives)
 * Sheets    : Striver A2Z #50 (Step 3.1: Easy)
 * Practice  : https://takeuforward.org/data-structure/longest-subarray-with-given-sum-k/
 *
 * QUESTION
 * Given an array of non-negative numbers and k, return the length of the longest subarray whose sum is exactly k.
 *
 * APPROACH
 * Because all numbers are ≥ 0, the window sum only grows when we extend right and only shrinks when we move left. Sliding window: extend right, then shrink from the left while sum > k; record the length when sum == k.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q025_LongestSubarraySumKPositives.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_LongestSubarraySumKPositives {
    static int longest(int[] a, long k) {
        int best = 0, l = 0;
        long sum = 0;
        for (int r = 0; r < a.length; r++) {
            sum += a[r];
            while (sum > k && l <= r) sum -= a[l++];
            if (sum == k) best = Math.max(best, r - l + 1);
        }
        return best;
    }

    static int brute(int[] a, long k) {
        int best = 0;
        for (int i = 0; i < a.length; i++) { long s = 0; for (int j = i; j < a.length; j++) { s += a[j]; if (s == k) best = Math.max(best, j - i + 1); } }
        return best;
    }

    public static void main(String[] args) {
        check(longest(new int[]{2, 3, 5, 1, 9}, 10), 3);
        check(longest(new int[]{1, 2, 3, 1, 1, 1, 1, 3, 3}, 6), 4);
        check(longest(new int[]{0, 0, 3, 0}, 3), 4);
        Random r = new Random(1);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(20), 0, 6).toArray();
            int k = r.nextInt(15);
            if (longest(a, k) != brute(a, k)) throw new AssertionError(Arrays.toString(a) + " " + k);
        }
        System.out.println("  300 random tests match the brute force   [OK]");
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
