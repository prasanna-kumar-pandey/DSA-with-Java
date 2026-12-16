/*
 * Problem   : Check if there exists a subsequence with sum K
 * Sheets    : Striver A2Z #164 (Step 7.2: Subsequences Pattern) · Love Babbar 450 #261 (BackTracking)
 *
 * QUESTION
 * Decide whether some subsequence of the array sums to K (the subset sum problem, solved by backtracking).
 *
 * APPROACH
 * Pick / not-pick returning a boolean; stop as soon as one branch succeeds. Prune when the running sum passes K (non-negative values).
 *
 * COMPLEXITY: Time O(2ⁿ) worst, Space O(n)
 *
 * Run: java Q021_SubsequenceSumKExists.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_SubsequenceSumKExists {
    static boolean exists(int[] a, int i, int sum, int k) {
        if (sum == k) return true;
        if (i == a.length || sum > k) return false;
        return exists(a, i + 1, sum + a[i], k) || exists(a, i + 1, sum, k);
    }

    public static void main(String[] args) {
        check(exists(new int[]{1, 2, 3, 4, 5}, 0, 0, 8), true);
        check(exists(new int[]{4, 3, 9, 2}, 0, 0, 10), false);
        check(exists(new int[]{3, 34, 4, 12, 5, 2}, 0, 0, 9), true);
        check(exists(new int[]{3, 34, 4, 12, 5, 2}, 0, 0, 30), false);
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
