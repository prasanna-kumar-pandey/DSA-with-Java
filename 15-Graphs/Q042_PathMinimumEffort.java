/*
 * Problem   : Path with minimum effort
 * Sheets    : Striver A2Z #361 (Step 15.4: Shortest Path Algorithms and Problems)
 * Practice  : https://leetcode.com/problems/path-with-minimum-effort/
 *
 * QUESTION
 * The effort of a route is the maximum absolute height difference between consecutive cells. Find the minimum effort from top-left to bottom-right.
 *
 * APPROACH
 * Dijkstra where a path's cost is the maximum edge on it: new cost = max(current effort, |h1 − h2|).
 *
 * COMPLEXITY: Time O(m·n log(m·n)), Space O(m·n)
 *
 * Run: java Q042_PathMinimumEffort.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q042_PathMinimumEffort {
    static int minimumEffortPath(int[][] h) {
        int m = h.length, n = h[0].length;
        int[][] eff = new int[m][n];
        for (int[] row : eff) Arrays.fill(row, Integer.MAX_VALUE);
        eff[0][0] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, 0, 0});
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!pq.isEmpty()) {
            int[] t = pq.poll();
            if (t[1] == m - 1 && t[2] == n - 1) return t[0];
            if (t[0] > eff[t[1]][t[2]]) continue;
            for (int[] d : dirs) {
                int r = t[1] + d[0], c = t[2] + d[1];
                if (r < 0 || c < 0 || r >= m || c >= n) continue;
                int ne = Math.max(t[0], Math.abs(h[r][c] - h[t[1]][t[2]]));
                if (ne < eff[r][c]) { eff[r][c] = ne; pq.offer(new int[]{ne, r, c}); }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        check(minimumEffortPath(new int[][]{{1, 2, 2}, {3, 8, 2}, {5, 3, 5}}), 2);
        check(minimumEffortPath(new int[][]{{1, 2, 3}, {3, 8, 4}, {5, 3, 5}}), 1);
        check(minimumEffortPath(new int[][]{{1, 2, 1, 1, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 2, 1, 2, 1}, {1, 1, 1, 2, 1}}), 0);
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
