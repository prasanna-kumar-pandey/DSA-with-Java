/*
 * Problem   : DEFKIN -Defense of a Kingdom
 * Sheets    : Love Babbar 450 #243 (Greedy)
 *
 * QUESTION
 * (SPOJ DEFKIN) A W×H grid has crossbow towers; each tower guards its whole row and column. Find the largest rectangle of cells not guarded by any tower.
 *
 * APPROACH
 * The free rectangle lies between two consecutive tower columns and two consecutive tower rows. Add 0 and W+1 (H+1) as sentinels, sort, find the largest gap − 1 in each direction, and multiply.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q030_DefenseOfKingdom.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_DefenseOfKingdom {
    static long largestPenalty(int w, int h, int[][] towers) {
        int n = towers.length;
        int[] xs = new int[n + 2], ys = new int[n + 2];
        for (int i = 0; i < n; i++) { xs[i] = towers[i][0]; ys[i] = towers[i][1]; }
        xs[n] = 0; xs[n + 1] = w + 1; ys[n] = 0; ys[n + 1] = h + 1;
        Arrays.sort(xs);
        Arrays.sort(ys);
        int dx = 0, dy = 0;
        for (int i = 1; i < n + 2; i++) { dx = Math.max(dx, xs[i] - xs[i - 1] - 1); dy = Math.max(dy, ys[i] - ys[i - 1] - 1); }
        return (long) dx * dy;
    }

    public static void main(String[] args) {
        check(largestPenalty(15, 8, new int[][]{{3, 8}, {11, 2}, {8, 6}}), 12L);
        check(largestPenalty(5, 5, new int[][]{}), 25L);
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
