/*
 * Problem   : Floyd Warshal Algorithm
 * Sheets    : Striver A2Z #367 (Step 15.4: Shortest Path Algorithms and Problems) · Love Babbar 450 #351 (Graph)
 * Practice  : https://takeuforward.org/data-structure/floyd-warshall-algorithm-g-42/
 *
 * QUESTION
 * Compute shortest distances between every pair of vertices (matrix with -1 for no edge); report a negative cycle if one exists.
 *
 * APPROACH
 * For each intermediate vertex k, update dist[i][j] = min(dist[i][j], dist[i][k] + dist[k][j]). A negative value on the diagonal afterwards means a negative cycle.
 *
 * COMPLEXITY: Time O(V³), Space O(V²)
 *
 * Run: java Q048_FloydWarshall.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q048_FloydWarshall {
    static final int INF = Integer.MAX_VALUE / 2;

    static int[][] floydWarshall(int[][] m) {
        int n = m.length;
        int[][] d = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) d[i][j] = i == j ? 0 : (m[i][j] == -1 ? INF : m[i][j]);
        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (d[i][k] + d[k][j] < d[i][j]) d[i][j] = d[i][k] + d[k][j];
        for (int[] row : d) for (int j = 0; j < n; j++) if (row[j] >= INF) row[j] = -1;
        return d;
    }

    static boolean negativeCycle(int[][] d) { for (int i = 0; i < d.length; i++) if (d[i][i] < 0) return true; return false; }

    public static void main(String[] args) {
        int[][] m = {{0, 1, 43}, {1, 0, 6}, {-1, -1, 0}};
        check(floydWarshall(m), new int[][]{{0, 1, 7}, {1, 0, 6}, {-1, -1, 0}});
        check(negativeCycle(floydWarshall(new int[][]{{0, 1, -1}, {-1, 0, -2}, {-1, -1, 0}})), false);
        check(negativeCycle(floydWarshall(new int[][]{{0, 1}, {-3, 0}})), true);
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
