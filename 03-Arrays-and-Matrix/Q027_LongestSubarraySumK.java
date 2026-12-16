/*
 * Problem   : Longest subarray with given sum(Positives + Negatives)
 * Sheets    : Striver A2Z #51 (Step 3.1: Easy)
 * Practice  : https://takeuforward.org/arrays/longest-subarray-with-sum-k-postives-and-negatives/
 *
 * QUESTION
 * Same as before but the array may contain negative numbers: return the length of the longest subarray with sum k.
 *
 * APPROACH
 * Prefix sums: a subarray (i, j] has sum k when prefix[j] - prefix[i] = k. Store the **first** index where each prefix sum occurs in a HashMap; at each j look up prefix[j] - k. Keep only the first occurrence so the subarray is the longest.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q027_LongestSubarraySumK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_LongestSubarraySumK {
    static int longest(int[] a, long k) {
        Map<Long, Integer> first = new HashMap<>();
        first.put(0L, -1);
        long sum = 0;
        int best = 0;
        for (int j = 0; j < a.length; j++) {
            sum += a[j];
            Integer i = first.get(sum - k);
            if (i != null) best = Math.max(best, j - i);
            first.putIfAbsent(sum, j);
        }
        return best;
    }

    static int brute(int[] a, long k) {
        int best = 0;
        for (int i = 0; i < a.length; i++) { long s = 0; for (int j = i; j < a.length; j++) { s += a[j]; if (s == k) best = Math.max(best, j - i + 1); } }
        return best;
    }

    public static void main(String[] args) {
        check(longest(new int[]{10, 5, 2, 7, 1, -10}, 15), 6);
        check(longest(new int[]{-5, 8, -14, 2, 4, 12}, -5), 5);
        check(longest(new int[]{1, -1, 5, -2, 3}, 3), 4);
        Random r = new Random(2);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(20), -5, 6).toArray();
            int k = r.nextInt(11) - 5;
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
