/*
 * Problem   : Find the smallest Divisor
 * Sheets    : Striver A2Z #98 (Step 4.3: Find Answers by BS in Search Space)
 * Practice  : https://leetcode.com/problems/find-the-smallest-divisor-given-a-threshold/
 *
 * QUESTION
 * Find the smallest positive divisor d such that Σ ceil(a[i] / d) ≤ threshold.
 *
 * APPROACH
 * The sum decreases as d grows, so binary search d in [1, max(a)].
 *
 * COMPLEXITY: Time O(n log max), Space O(1)
 *
 * Run: java Q042_SmallestDivisor.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q042_SmallestDivisor {
    static int smallestDivisor(int[] a, int threshold) {
        int lo = 1, hi = Arrays.stream(a).max().getAsInt(), ans = hi;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            long sum = 0;
            for (int x : a) sum += (x + mid - 1) / mid;
            if (sum <= threshold) { ans = mid; hi = mid - 1; } else lo = mid + 1;
        }
        return ans;
    }

    public static void main(String[] args) {
        check(smallestDivisor(new int[]{1, 2, 5, 9}, 6), 5);
        check(smallestDivisor(new int[]{44, 22, 33, 11, 1}, 5), 44);
        check(smallestDivisor(new int[]{1, 2, 3, 4, 5}, 8), 3);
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
