/*
 * Problem   : Swim in rising water
 * Sheets    : Striver A2Z #379 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems)
 * Practice  : https://leetcode.com/problems/swim-in-rising-water/
 *
 * QUESTION
 * grid[i][j] is the elevation. At time t you can swim between adjacent cells with elevation ≤ t. Return the least time to go from the top-left to the bottom-right.
 *
 * APPROACH
 * Dijkstra-like with a min-heap on the maximum elevation along the path (the time needed). Equivalently, add cells in increasing elevation with DSU until start and end are connected.
 *
 * COMPLEXITY: Time O(n² log n), Space O(n²)
 *
 * Run: java Q059_SwimRisingWater.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q059_SwimRisingWater {
    static int swimInWater(int[][] g) {
        int n = g.length;
        boolean[][] seen = new boolean[n][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{g[0][0], 0, 0});
        seen[0][0] = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (true) {
            int[] t = pq.poll();
            if (t[1] == n - 1 && t[2] == n - 1) return t[0];
            for (int[] d : dirs) {
                int r = t[1] + d[0], c = t[2] + d[1];
                if (r >= 0 && c >= 0 && r < n && c < n && !seen[r][c]) { seen[r][c] = true; pq.offer(new int[]{Math.max(t[0], g[r][c]), r, c}); }
            }
        }
    }

    public static void main(String[] args) {
        check(swimInWater(new int[][]{{0, 2}, {1, 3}}), 3);
        check(swimInWater(new int[][]{{0, 1, 2, 3, 4}, {24, 23, 22, 21, 5}, {12, 13, 14, 15, 16}, {11, 17, 18, 19, 20}, {10, 9, 8, 7, 6}}), 16);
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
