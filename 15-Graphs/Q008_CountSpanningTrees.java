/*
 * Problem   : Total no. of Spanning tree in a graph
 * Sheets    : Love Babbar 450 #349 (Graph)
 *
 * QUESTION
 * Count the spanning trees of an undirected graph.
 *
 * APPROACH
 * Kirchhoff's matrix-tree theorem: build the Laplacian L = D − A, delete any one row and column, and take the determinant. The determinant is computed exactly with fraction-free Bareiss elimination (integer arithmetic).
 *
 * COMPLEXITY: Time O(n³), Space O(n²)
 *
 * Run: java Q008_CountSpanningTrees.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_CountSpanningTrees {
    static long det(long[][] m) {
        int n = m.length;
        long sign = 1, prev = 1;
        for (int k = 0; k < n - 1; k++) {
            if (m[k][k] == 0) {
                int r = k + 1;
                while (r < n && m[r][k] == 0) r++;
                if (r == n) return 0;
                long[] t = m[k]; m[k] = m[r]; m[r] = t;
                sign = -sign;
            }
            for (int i = k + 1; i < n; i++)
                for (int j = k + 1; j < n; j++) m[i][j] = (m[i][j] * m[k][k] - m[i][k] * m[k][j]) / prev;
            prev = m[k][k];
        }
        return sign * m[n - 1][n - 1];
    }

    static long countSpanningTrees(int n, int[][] edges) {
        if (n == 1) return 1;
        long[][] lap = new long[n][n];
        for (int[] e : edges) { lap[e[0]][e[0]]++; lap[e[1]][e[1]]++; lap[e[0]][e[1]]--; lap[e[1]][e[0]]--; }
        long[][] minor = new long[n - 1][n - 1];
        for (int i = 1; i < n; i++) for (int j = 1; j < n; j++) minor[i - 1][j - 1] = lap[i][j];
        return det(minor);
    }

    public static void main(String[] args) {
        int[][] k4 = {{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}, {2, 3}};
        check(countSpanningTrees(4, k4), 16L);                                  // Cayley: n^(n-2)
        check(countSpanningTrees(4, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}}), 4L);
        List<int[]> k6 = new ArrayList<>();
        for (int i = 0; i < 6; i++) for (int j = i + 1; j < 6; j++) k6.add(new int[]{i, j});
        check(countSpanningTrees(6, k6.toArray(new int[0][])), 1296L);
        check(countSpanningTrees(3, new int[][]{{0, 1}}), 0L);                  // disconnected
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
