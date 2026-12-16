/*
 * Problem   : Shortest path in a binary maze
 * Sheets    : Striver A2Z #360 (Step 15.4: Shortest Path Algorithms and Problems)
 * Practice  : https://leetcode.com/problems/shortest-path-in-binary-matrix/
 *
 * QUESTION
 * In an n×n binary grid, find the length of the shortest clear path (cells with 0) from the top-left to the bottom-right moving in 8 directions; -1 if none.
 *
 * APPROACH
 * BFS from (0, 0) counting cells; all moves cost 1, so BFS gives the shortest path (Dijkstra with unit weights reduces to BFS).
 *
 * COMPLEXITY: Time O(n²), Space O(n²)
 *
 * Run: java Q041_ShortestPathBinaryMaze.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q041_ShortestPathBinaryMaze {
    static int shortestPathBinaryMatrix(int[][] g) {
        int n = g.length;
        if (g[0][0] != 0 || g[n - 1][n - 1] != 0) return -1;
        int[][] dist = new int[n][n];
        dist[0][0] = 1;
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0});
        while (!q.isEmpty()) {
            int[] c = q.poll();
            if (c[0] == n - 1 && c[1] == n - 1) return dist[c[0]][c[1]];
            for (int dr = -1; dr <= 1; dr++) for (int dc = -1; dc <= 1; dc++) {
                int r = c[0] + dr, col = c[1] + dc;
                if (r >= 0 && col >= 0 && r < n && col < n && g[r][col] == 0 && dist[r][col] == 0) { dist[r][col] = dist[c[0]][c[1]] + 1; q.offer(new int[]{r, col}); }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        check(shortestPathBinaryMatrix(new int[][]{{0, 1}, {1, 0}}), 2);
        check(shortestPathBinaryMatrix(new int[][]{{0, 0, 0}, {1, 1, 0}, {1, 1, 0}}), 4);
        check(shortestPathBinaryMatrix(new int[][]{{1, 0, 0}, {1, 1, 0}, {1, 1, 0}}), -1);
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
