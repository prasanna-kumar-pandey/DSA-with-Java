/*
 * Problem   : Making a Large Island
 * Sheets    : Striver A2Z #378 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems)
 * Practice  : https://leetcode.com/problems/making-a-large-island/
 *
 * QUESTION
 * You may change at most one 0 to 1 in a binary grid. Return the size of the largest island possible.
 *
 * APPROACH
 * Label each island with an id and record its size (DSU or DFS). For every 0 cell, sum the sizes of the distinct neighbouring islands + 1. Also consider the grid with no change (all 1s).
 *
 * COMPLEXITY: Time O(n²), Space O(n²)
 *
 * Run: java Q058_MakingLargeIsland.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q058_MakingLargeIsland {
    static int largestIsland(int[][] g) {
        int n = g.length, id = 2;
        Map<Integer, Integer> size = new HashMap<>();
        for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) if (g[r][c] == 1) size.put(id, paint(g, r, c, id++));
        int best = size.values().stream().max(Integer::compare).orElse(0);
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) {
            if (g[r][c] != 0) continue;
            Set<Integer> seen = new HashSet<>();
            int total = 1;
            for (int[] d : dirs) {
                int nr = r + d[0], nc = c + d[1];
                if (nr >= 0 && nc >= 0 && nr < n && nc < n && g[nr][nc] > 1 && seen.add(g[nr][nc])) total += size.get(g[nr][nc]);
            }
            best = Math.max(best, total);
        }
        return best;
    }

    static int paint(int[][] g, int r, int c, int id) {
        if (r < 0 || c < 0 || r >= g.length || c >= g.length || g[r][c] != 1) return 0;
        g[r][c] = id;
        return 1 + paint(g, r + 1, c, id) + paint(g, r - 1, c, id) + paint(g, r, c + 1, id) + paint(g, r, c - 1, id);
    }

    public static void main(String[] args) {
        check(largestIsland(new int[][]{{1, 0}, {0, 1}}), 3);
        check(largestIsland(new int[][]{{1, 1}, {1, 0}}), 4);
        check(largestIsland(new int[][]{{1, 1}, {1, 1}}), 4);
        check(largestIsland(new int[][]{{0, 0}, {0, 0}}), 1);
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
