/*
 * Problem   : Find shortest safe route in a path with landmines
 * Sheets    : Love Babbar 450 #264 (BackTracking)
 *
 * QUESTION
 * In a grid, 0 is a landmine and the 4 cells around a mine are unsafe too. Find the minimum number of moves from any safe cell of the first column to any safe cell of the last column (-1 if impossible).
 *
 * APPROACH
 * Mark unsafe cells, then multi-source BFS starting from every safe cell in the first column.
 *
 * COMPLEXITY: Time O(R·C), Space O(R·C)
 *
 * Run: java Q008_ShortestSafeRoute.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_ShortestSafeRoute {
    static int shortestSafeRoute(int[][] g) {
        int R = g.length, C = g[0].length;
        boolean[][] safe = new boolean[R][C];
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int r = 0; r < R; r++) for (int c = 0; c < C; c++) safe[r][c] = g[r][c] == 1;
        for (int r = 0; r < R; r++) for (int c = 0; c < C; c++) if (g[r][c] == 0)
            for (int[] d : dirs) { int nr = r + d[0], nc = c + d[1]; if (nr >= 0 && nc >= 0 && nr < R && nc < C) safe[nr][nc] = false; }
        int[][] dist = new int[R][C];
        for (int[] row : dist) Arrays.fill(row, -1);
        Deque<int[]> q = new ArrayDeque<>();
        for (int r = 0; r < R; r++) if (safe[r][0]) { dist[r][0] = 0; q.offer(new int[]{r, 0}); }
        while (!q.isEmpty()) {
            int[] cur = q.poll();
            if (cur[1] == C - 1) return dist[cur[0]][cur[1]];
            for (int[] d : dirs) {
                int nr = cur[0] + d[0], nc = cur[1] + d[1];
                if (nr >= 0 && nc >= 0 && nr < R && nc < C && safe[nr][nc] && dist[nr][nc] == -1) { dist[nr][nc] = dist[cur[0]][cur[1]] + 1; q.offer(new int[]{nr, nc}); }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        check(shortestSafeRoute(new int[][]{{1, 1, 1, 1}, {1, 1, 0, 1}, {1, 1, 1, 1}, {1, 1, 1, 1}}), 3);
        check(shortestSafeRoute(new int[][]{{1, 0, 1}, {1, 1, 1}}), -1);
        check(shortestSafeRoute(new int[][]{{1, 1, 1, 1, 1}, {1, 1, 1, 0, 1}, {1, 1, 1, 1, 1}, {0, 1, 1, 1, 1}}), 6);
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
