/*
 * Problem   : Rat in a Maze
 * Sheets    : Striver A2Z #174 (Step 7.3: Trying out all Combos / Hard) · Love Babbar 450 #254 (BackTracking) · Love Babbar 450 #335 (Graph)
 * Practice  : https://takeuforward.org/data-structure/rat-in-a-maze/
 *
 * QUESTION
 * A rat starts at (0,0) of an n×n maze (1 = open, 0 = blocked) and must reach (n-1, n-1) moving D, L, R, U without revisiting a cell. Return all paths as direction strings in lexicographic order.
 *
 * APPROACH
 * DFS trying directions in the order D, L, R, U (alphabetical), marking cells visited and unmarking on backtrack.
 *
 * COMPLEXITY: Time O(4^(n²)) worst, Space O(n²)
 *
 * Run: java Q031_RatInAMaze.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_RatInAMaze {
    static final int[] DR = {1, 0, 0, -1}, DC = {0, -1, 1, 0};
    static final char[] DIR = {'D', 'L', 'R', 'U'};

    static void dfs(int[][] m, int r, int c, boolean[][] vis, StringBuilder path, List<String> out) {
        int n = m.length;
        if (r == n - 1 && c == n - 1) { out.add(path.toString()); return; }
        vis[r][c] = true;
        for (int k = 0; k < 4; k++) {
            int nr = r + DR[k], nc = c + DC[k];
            if (nr >= 0 && nc >= 0 && nr < n && nc < n && m[nr][nc] == 1 && !vis[nr][nc]) {
                path.append(DIR[k]);
                dfs(m, nr, nc, vis, path, out);
                path.deleteCharAt(path.length() - 1);
            }
        }
        vis[r][c] = false;
    }

    static List<String> findPaths(int[][] m) {
        List<String> out = new ArrayList<>();
        if (m[0][0] == 1 && m[m.length - 1][m.length - 1] == 1) dfs(m, 0, 0, new boolean[m.length][m.length], new StringBuilder(), out);
        return out;
    }

    public static void main(String[] args) {
        check(findPaths(new int[][]{{1, 0, 0, 0}, {1, 1, 0, 1}, {1, 1, 0, 0}, {0, 1, 1, 1}}), List.of("DDRDRR", "DRDDRR"));
        check(findPaths(new int[][]{{1, 0}, {1, 0}}), List.of());
        check(findPaths(new int[][]{{1, 1}, {1, 1}}), List.of("DR", "RD"));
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
