/*
 * Problem   : Split array –Largest Sum
 * Sheets    : Striver A2Z #103 (Step 4.3: Find Answers by BS in Search Space) · Striver A2Z #458 (Step 4.3: Find Answers by BS in Search Space) · Love Babbar 450 #119 (Searching & Sorting)
 * Practice  : https://leetcode.com/problems/split-array-largest-sum/
 *
 * QUESTION
 * Split an array into k non-empty contiguous parts minimising the largest part sum. The Painter's Partition problem is the same: k painters, boards of given lengths, each painter paints contiguous boards, minimise the time (= largest total length).
 *
 * APPROACH
 * Identical to book allocation: binary search the largest sum in [max, total], greedy count of parts.
 *
 * COMPLEXITY: Time O(n log Σ), Space O(1)
 *
 * Run: java Q047_SplitArrayLargestSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q047_SplitArrayLargestSum {
    static long splitArray(int[] a, int k) {
        long lo = Arrays.stream(a).max().getAsInt(), hi = Arrays.stream(a).asLongStream().sum(), ans = hi;
        while (lo <= hi) {
            long mid = lo + (hi - lo) / 2;
            int parts = 1;
            long sum = 0;
            for (int x : a) {
                if (sum + x > mid) { parts++; sum = 0; }
                sum += x;
            }
            if (parts <= k) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(splitArray(new int[]{7, 2, 5, 10, 8}, 2), 18L);
        check(splitArray(new int[]{1, 2, 3, 4, 5}, 2), 9L);
        check(splitArray(new int[]{10, 20, 30, 40}, 2), 60L);          // painter's partition example
        check(splitArray(new int[]{5, 10, 30, 20, 15}, 3), 35L);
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
