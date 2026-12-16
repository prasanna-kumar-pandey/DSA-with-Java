/*
 * Problem   : Number of Enclaves [flood fill implementation –multisource]
 * Sheets    : Striver A2Z #343 (Step 15.2: Problems on BFS/DFS)
 * Practice  : https://leetcode.com/problems/number-of-enclaves/
 *
 * QUESTION
 * Count land cells (1) from which you cannot walk off the grid boundary.
 *
 * APPROACH
 * Multi-source flood from all boundary land cells marking them reachable; count the unmarked land.
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n)
 *
 * Run: java Q023_NumberOfEnclaves.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_NumberOfEnclaves {
    static void sink(int[][] g, int r, int c) {
        if (r < 0 || c < 0 || r >= g.length || c >= g[0].length || g[r][c] != 1) return;
        g[r][c] = 0;
        sink(g, r + 1, c); sink(g, r - 1, c); sink(g, r, c + 1); sink(g, r, c - 1);
    }

    static int numEnclaves(int[][] g) {
        int m = g.length, n = g[0].length, count = 0;
        for (int i = 0; i < m; i++) { sink(g, i, 0); sink(g, i, n - 1); }
        for (int j = 0; j < n; j++) { sink(g, 0, j); sink(g, m - 1, j); }
        for (int[] row : g) for (int x : row) count += x;
        return count;
    }

    public static void main(String[] args) {
        check(numEnclaves(new int[][]{{0, 0, 0, 0}, {1, 0, 1, 0}, {0, 1, 1, 0}, {0, 0, 0, 0}}), 3);
        check(numEnclaves(new int[][]{{0, 1, 1, 0}, {0, 0, 1, 0}, {0, 0, 1, 0}, {0, 0, 0, 0}}), 0);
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
