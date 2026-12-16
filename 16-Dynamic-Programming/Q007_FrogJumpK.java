/*
 * Problem   : Frog Jump with k distances(DP-4)
 * Sheets    : Striver A2Z #386 (Step 16.2: 1D DP)
 * Practice  : https://takeuforward.org/data-structure/dynamic-programming-frog-jump-with-k-distances-dp-4/
 *
 * QUESTION
 * Same frog, but it can jump up to k stairs ahead.
 *
 * APPROACH
 * dp[i] = min over j = 1..k of dp[i − j] + |h[i] − h[i − j]|.
 *
 * COMPLEXITY: Time O(n·k), Space O(n)
 *
 * Run: java Q007_FrogJumpK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_FrogJumpK {
    static int frogJumpK(int[] h, int k) {
        int[] dp = new int[h.length];
        for (int i = 1; i < h.length; i++) {
            dp[i] = Integer.MAX_VALUE;
            for (int j = 1; j <= k && i - j >= 0; j++) dp[i] = Math.min(dp[i], dp[i - j] + Math.abs(h[i] - h[i - j]));
        }
        return dp[h.length - 1];
    }

    public static void main(String[] args) {
        check(frogJumpK(new int[]{10, 30, 40, 50, 20}, 3), 30);
        check(frogJumpK(new int[]{10, 20, 10}, 1), 20);
        check(frogJumpK(new int[]{10, 20, 30, 10}, 2), 20);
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
