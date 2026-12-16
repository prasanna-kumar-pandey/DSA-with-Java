/*
 * Problem   : Gold Mine Problem
 * Sheets    : Love Babbar 450 #388 (Dynamic Programming)
 *
 * QUESTION
 * A miner starts in any row of the first column and moves right, right-up or right-down, collecting gold. Maximise the gold collected.
 *
 * APPROACH
 * Process columns from right to left: best[r][c] = gold[r][c] + max(best of the three cells in column c + 1). The answer is the maximum in the first column.
 *
 * COMPLEXITY: Time O(n·m), Space O(n·m)
 *
 * Run: java Q010_GoldMine.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_GoldMine {
    static int maxGold(int[][] g) {
        int n = g.length, m = g[0].length;
        int[][] dp = new int[n][m];
        for (int c = m - 1; c >= 0; c--)
            for (int r = 0; r < n; r++) {
                int right = c + 1 < m ? dp[r][c + 1] : 0;
                int up = c + 1 < m && r > 0 ? dp[r - 1][c + 1] : 0;
                int down = c + 1 < m && r + 1 < n ? dp[r + 1][c + 1] : 0;
                dp[r][c] = g[r][c] + Math.max(right, Math.max(up, down));
            }
        int best = 0;
        for (int r = 0; r < n; r++) best = Math.max(best, dp[r][0]);
        return best;
    }

    public static void main(String[] args) {
        check(maxGold(new int[][]{{1, 3, 3}, {2, 1, 4}, {0, 6, 4}}), 12);
        check(maxGold(new int[][]{{1, 3, 1, 5}, {2, 2, 4, 1}, {5, 0, 2, 3}, {0, 6, 1, 2}}), 16);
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
