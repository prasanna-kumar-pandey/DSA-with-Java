/*
 * Problem   : Ninja's Training (DP 7)
 * Sheets    : Striver A2Z #389 (Step 16.3: 2D/3D DP and DP on Grids)
 * Practice  : https://takeuforward.org/data-structure/dynamic-programming-ninjas-training-dp-7/
 *
 * QUESTION
 * Each day a ninja does one of three activities with given points; the same activity cannot be done on two consecutive days. Maximise the total points.
 *
 * APPROACH
 * dp[day][last] = best total up to this day when yesterday's activity was `last` (3 = none). Transition over today's activity ≠ last. Keep one row of 4 values.
 *
 * COMPLEXITY: Time O(n · 4 · 3), Space O(4)
 *
 * Run: java Q013_NinjaTraining.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q013_NinjaTraining {
    static int ninjaTraining(int[][] pts) {
        int[] prev = new int[4];
        for (int last = 0; last < 4; last++)
            for (int t = 0; t < 3; t++) if (t != last) prev[last] = Math.max(prev[last], pts[0][t]);
        for (int day = 1; day < pts.length; day++) {
            int[] cur = new int[4];
            for (int last = 0; last < 4; last++)
                for (int t = 0; t < 3; t++) if (t != last) cur[last] = Math.max(cur[last], pts[day][t] + prev[t]);
            prev = cur;
        }
        return prev[3];
    }

    public static void main(String[] args) {
        check(ninjaTraining(new int[][]{{1, 2, 5}, {3, 1, 1}, {3, 3, 3}}), 11);
        check(ninjaTraining(new int[][]{{10, 40, 70}, {20, 50, 80}, {30, 60, 90}}), 210);
        check(ninjaTraining(new int[][]{{18, 11, 19}, {4, 13, 7}, {1, 8, 13}}), 45);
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
