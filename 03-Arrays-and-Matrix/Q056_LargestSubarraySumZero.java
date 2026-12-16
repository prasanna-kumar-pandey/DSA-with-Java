/*
 * Problem   : Largest Subarray with Sum 0
 * Sheets    : Striver A2Z #455 (Step 3.3: Hard)
 *
 * QUESTION
 * Find the length of the longest subarray whose sum is 0 (the array may contain negative numbers).
 *
 * APPROACH
 * Prefix sums: a subarray (i, j] sums to 0 exactly when prefix[i] == prefix[j]. Store the first index at which each prefix sum appears (with prefix 0 at index −1); for every j the longest zero-sum subarray ending at j starts right after the first occurrence of the same prefix sum.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q056_LargestSubarraySumZero.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q056_LargestSubarraySumZero {
    static int maxLen(int[] a) {
        Map<Long, Integer> first = new HashMap<>();
        first.put(0L, -1);
        long sum = 0;
        int best = 0;
        for (int j = 0; j < a.length; j++) {
            sum += a[j];
            Integer i = first.putIfAbsent(sum, j);
            if (i != null) best = Math.max(best, j - i);
        }
        return best;
    }

    static int brute(int[] a) {
        int best = 0;
        for (int i = 0; i < a.length; i++) { long s = 0; for (int j = i; j < a.length; j++) { s += a[j]; if (s == 0) best = Math.max(best, j - i + 1); } }
        return best;
    }

    public static void main(String[] args) {
        check(maxLen(new int[]{15, -2, 2, -8, 1, 7, 10, 23}), 5);
        check(maxLen(new int[]{2, 10, 4}), 0);
        check(maxLen(new int[]{1, 0, -4, 3, 1, 0}), 5);          // 0 -4 3 1 0
        Random r = new Random(23);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(25), -5, 6).toArray();
            if (maxLen(a) != brute(a)) throw new AssertionError(Arrays.toString(a));
        }
        System.out.println("  300 random arrays match the O(n^2) brute force   [OK]");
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
