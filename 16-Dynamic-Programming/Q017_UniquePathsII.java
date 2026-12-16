/*
 * Problem   : Grid Unique Paths 2 (DP 9)
 * Sheets    : Striver A2Z #391 (Step 16.3: 2D/3D DP and DP on Grids)
 * Practice  : https://leetcode.com/problems/unique-paths-ii/
 *
 * QUESTION
 * Unique paths when some cells are obstacles (1).
 *
 * APPROACH
 * Same DP; an obstacle cell has 0 ways.
 *
 * COMPLEXITY: Time O(m·n), Space O(n)
 *
 * Run: java Q017_UniquePathsII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_UniquePathsII {
    static int uniquePathsWithObstacles(int[][] g) {
        int n = g[0].length;
        int[] row = new int[n];
        row[0] = g[0][0] == 1 ? 0 : 1;
        for (int[] r : g)
            for (int j = 0; j < n; j++) {
                if (r[j] == 1) row[j] = 0;
                else if (j > 0) row[j] += row[j - 1];
            }
        return row[n - 1];
    }

    public static void main(String[] args) {
        check(uniquePathsWithObstacles(new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}), 2);
        check(uniquePathsWithObstacles(new int[][]{{0, 1}, {0, 0}}), 1);
        check(uniquePathsWithObstacles(new int[][]{{1}}), 0);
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
