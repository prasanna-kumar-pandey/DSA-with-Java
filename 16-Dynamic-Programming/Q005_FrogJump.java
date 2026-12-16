/*
 * Problem   : Frog Jump(DP-3)
 * Sheets    : Striver A2Z #385 (Step 16.2: 1D DP)
 * Practice  : https://takeuforward.org/data-structure/dynamic-programming-frog-jump-dp-3/
 *
 * QUESTION
 * A frog is on stair 0 and wants to reach stair n − 1, jumping 1 or 2 stairs. A jump from i to j costs |h[i] − h[j]|. Minimise the total cost.
 *
 * APPROACH
 * dp[i] = min(dp[i−1] + |h[i]−h[i−1]|, dp[i−2] + |h[i]−h[i−2]|). Two variables suffice.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q005_FrogJump.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_FrogJump {
    static int frogJump(int[] h) {
        int prev2 = 0, prev = 0;
        for (int i = 1; i < h.length; i++) {
            int one = prev + Math.abs(h[i] - h[i - 1]);
            int two = i > 1 ? prev2 + Math.abs(h[i] - h[i - 2]) : Integer.MAX_VALUE;
            prev2 = prev;
            prev = Math.min(one, two);
        }
        return prev;
    }

    public static void main(String[] args) {
        check(frogJump(new int[]{10, 20, 30, 10}), 20);
        check(frogJump(new int[]{10, 50, 10}), 0);
        check(frogJump(new int[]{7, 4, 4, 2, 6, 6, 3, 4}), 7);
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
