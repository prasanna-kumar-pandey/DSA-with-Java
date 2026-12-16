/*
 * Problem   : Maximum sum of non-adjacent elements (DP 5)
 * Sheets    : Striver A2Z #387 (Step 16.2: 1D DP) · Love Babbar 450 #101 (Searching & Sorting)
 * Practice  : https://takeuforward.org/data-structure/maximum-sum-of-non-adjacent-elements-dp-5/
 *
 * QUESTION
 * Return the maximum sum of elements with no two adjacent elements chosen.
 *
 * APPROACH
 * pick = a[i] + dp[i − 2], notPick = dp[i − 1]; dp[i] = max. Keep two variables.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q009_MaxSumNonAdjacent.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_MaxSumNonAdjacent {
    static long maxNonAdjacent(int[] a) {
        long prev2 = 0, prev = 0;
        for (int x : a) {
            long cur = Math.max(prev, prev2 + x);
            prev2 = prev;
            prev = cur;
        }
        return prev;
    }

    static long brute(int[] a, int i) { return i >= a.length ? 0 : Math.max(a[i] + brute(a, i + 2), brute(a, i + 1)); }

    public static void main(String[] args) {
        check(maxNonAdjacent(new int[]{2, 1, 4, 9}), 11L);
        check(maxNonAdjacent(new int[]{5, 5, 10, 100, 10, 5}), 110L);
        check(maxNonAdjacent(new int[]{1, 2, 3}), 4L);
        Random r = new Random(1);
        for (int t = 0; t < 200; t++) {
            int[] a = r.ints(r.nextInt(15), 0, 50).toArray();
            if (maxNonAdjacent(a) != brute(a, 0)) throw new AssertionError();
        }
        System.out.println("  200 random arrays match the recursion   [OK]");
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
