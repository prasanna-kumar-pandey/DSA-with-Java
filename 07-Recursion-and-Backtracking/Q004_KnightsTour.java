/*
 * Problem   : The Knight’s tour problem
 * Sheets    : Love Babbar 450 #262 (BackTracking)
 *
 * QUESTION
 * Find a sequence of knight moves that visits every square of an n×n board exactly once (starting at the top-left corner).
 *
 * APPROACH
 * Backtracking with Warnsdorff's heuristic: try the next squares in increasing order of their number of onward moves (visit hard-to-reach squares first). This finds a tour almost without backtracking; plain backtracking would also work but is exponentially slower.
 *
 * COMPLEXITY: Exponential worst case; near O(n²) with the heuristic
 *
 * Run: java Q004_KnightsTour.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_KnightsTour {
    static final int[] DR = {2, 1, -1, -2, -2, -1, 1, 2}, DC = {1, 2, 2, 1, -1, -2, -2, -1};

    static int degree(int[][] b, int r, int c) {
        int n = b.length, d = 0;
        for (int k = 0; k < 8; k++) { int nr = r + DR[k], nc = c + DC[k]; if (nr >= 0 && nc >= 0 && nr < n && nc < n && b[nr][nc] == 0) d++; }
        return d;
    }

    static boolean solve(int[][] b, int r, int c, int step) {
        int n = b.length;
        b[r][c] = step;
        if (step == n * n) return true;
        List<int[]> next = new ArrayList<>();
        for (int k = 0; k < 8; k++) { int nr = r + DR[k], nc = c + DC[k]; if (nr >= 0 && nc >= 0 && nr < n && nc < n && b[nr][nc] == 0) next.add(new int[]{nr, nc, degree(b, nr, nc)}); }
        next.sort(Comparator.comparingInt(x -> x[2]));
        for (int[] m : next) if (solve(b, m[0], m[1], step + 1)) return true;
        b[r][c] = 0;
        return false;
    }

    static int[][] tour(int n) { int[][] b = new int[n][n]; return solve(b, 0, 0, 1) ? b : null; }

    static boolean validTour(int[][] b) {
        int n = b.length;
        int[][] pos = new int[n * n + 1][];
        for (int r = 0; r < n; r++) for (int c = 0; c < n; c++) pos[b[r][c]] = new int[]{r, c};
        for (int s = 1; s < n * n; s++) {
            int dr = Math.abs(pos[s][0] - pos[s + 1][0]), dc = Math.abs(pos[s][1] - pos[s + 1][1]);
            if (dr * dc != 2) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        check(validTour(tour(5)), true);
        check(validTour(tour(8)), true);
        check(tour(3) == null, true);
        int[][] b = tour(5);
        for (int[] row : b) System.out.println("  " + Arrays.toString(row));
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
