/*
 * Problem   : Smallest subset with sum greater than all other elements
 * Sheets    : Love Babbar 450 #241 (Greedy)
 *
 * QUESTION
 * Find the size of the smallest subset whose sum is strictly greater than the sum of all remaining elements.
 *
 * APPROACH
 * Sort descending and take the largest elements until the taken sum exceeds the rest.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q028_SmallestSubsetGreaterSum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_SmallestSubsetGreaterSum {
    static int minSubset(int[] arr) {
        int[] a = arr.clone();
        Arrays.sort(a);
        long total = Arrays.stream(a).asLongStream().sum(), taken = 0;
        int count = 0;
        for (int i = a.length - 1; i >= 0 && taken <= total - taken; i--) { taken += a[i]; count++; }
        return count;
    }

    public static void main(String[] args) {
        check(minSubset(new int[]{2, 17, 7, 3}), 1);
        check(minSubset(new int[]{20, 12, 18, 4}), 2);
        check(minSubset(new int[]{1, 1, 1, 1}), 3);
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
