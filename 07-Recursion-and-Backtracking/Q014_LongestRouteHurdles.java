/*
 * Problem   : Longest Possible Route in a Matrix with Hurdles
 * Sheets    : Love Babbar 450 #269 (BackTracking)
 *
 * QUESTION
 * Find the length of the longest simple path from source to destination in a grid where 0 cells are hurdles (moves in 4 directions); -1 if unreachable.
 *
 * APPROACH
 * Backtracking DFS: mark the cell, try 4 neighbours, unmark; keep the maximum path length that reaches the destination.
 *
 * COMPLEXITY: Time O(4^(R·C)) worst, Space O(R·C)
 *
 * Run: java Q014_LongestRouteHurdles.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_LongestRouteHurdles {
    static int longest(int[][] g, int r, int c, int dr, int dc, boolean[][] vis) {
        if (r == dr && c == dc) return 0;
        vis[r][c] = true;
        int best = -1;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] d : dirs) {
            int nr = r + d[0], nc = c + d[1];
            if (nr < 0 || nc < 0 || nr >= g.length || nc >= g[0].length || g[nr][nc] == 0 || vis[nr][nc]) continue;
            int sub = longest(g, nr, nc, dr, dc, vis);
            if (sub >= 0) best = Math.max(best, sub + 1);
        }
        vis[r][c] = false;
        return best;
    }

    static int longestPath(int[][] g, int sr, int sc, int dr, int dc) {
        if (g[sr][sc] == 0 || g[dr][dc] == 0) return -1;
        return longest(g, sr, sc, dr, dc, new boolean[g.length][g[0].length]);
    }

    public static void main(String[] args) {
        int[][] g = {{1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {1, 1, 0, 1, 1, 0, 1, 1, 0, 1}, {1, 1, 1, 1, 1, 1, 1, 1, 1, 1}};
        check(longestPath(g, 0, 0, 1, 7), 24);
        check(longestPath(new int[][]{{1, 0}, {0, 1}}, 0, 0, 1, 1), -1);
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
