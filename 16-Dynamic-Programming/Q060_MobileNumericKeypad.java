/*
 * Problem   : Mobile Numeric Keypad Problem [ IMP ]
 * Sheets    : Love Babbar 450 #431 (Dynamic Programming)
 *
 * QUESTION
 * On a phone keypad, count the numbers of length n where each next digit is the same key or an adjacent key (up, down, left, right). The keys * and # are not allowed.
 *
 * APPROACH
 * dp[d] = numbers of the current length ending with digit d; next[d] = Σ dp[e] over e ∈ {d} ∪ neighbours(d).
 *
 * COMPLEXITY: Time O(n · 10 · 5), Space O(10)
 *
 * Run: java Q060_MobileNumericKeypad.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q060_MobileNumericKeypad {
    static final int[][] MOVES = {{0, 8}, {1, 2, 4}, {2, 1, 3, 5}, {3, 2, 6}, {4, 1, 5, 7}, {5, 2, 4, 6, 8}, {6, 3, 5, 9}, {7, 4, 8}, {8, 5, 7, 9, 0}, {9, 6, 8}};

    static long getCount(int n) {
        long[] dp = new long[10];
        Arrays.fill(dp, 1);
        for (int len = 2; len <= n; len++) {
            long[] nx = new long[10];
            for (int d = 0; d < 10; d++) for (int e : MOVES[d]) nx[d] += dp[e];
            dp = nx;
        }
        return Arrays.stream(dp).sum();
    }

    public static void main(String[] args) {
        check(getCount(1), 10L);
        check(getCount(2), 36L);
        check(getCount(3), 138L);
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
