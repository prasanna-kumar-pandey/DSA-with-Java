/*
 * Problem   : 3-d DP : Ninja and his friends (DP-13)
 * Sheets    : Striver A2Z #395 (Step 16.3: 2D/3D DP and DP on Grids)
 * Practice  : https://takeuforward.org/data-structure/3-d-dp-ninja-and-his-friends-dp-13/
 *
 * QUESTION
 * Two friends start at the top-left and top-right corners of a grid and move down one row at a time (column −1, 0 or +1). Each collects the cell value; a cell visited by both counts once. Maximise the total (3-D DP, "Ninja and his friends").
 *
 * APPROACH
 * State (row, c1, c2). Both move together, so 9 combinations per step. Tabulate from the last row upward keeping a 2-D layer of c1 × c2.
 *
 * COMPLEXITY: Time O(rows · cols² · 9), Space O(cols²)
 *
 * Run: java Q025_CherryPickupTwoRobots.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_CherryPickupTwoRobots {
    static int cherryPickup(int[][] g) {
        int r = g.length, c = g[0].length;
        int[][] next = new int[c][c];
        for (int a = 0; a < c; a++) for (int b = 0; b < c; b++) next[a][b] = a == b ? g[r - 1][a] : g[r - 1][a] + g[r - 1][b];
        for (int i = r - 2; i >= 0; i--) {
            int[][] cur = new int[c][c];
            for (int a = 0; a < c; a++) for (int b = 0; b < c; b++) {
                int best = Integer.MIN_VALUE;
                for (int da = -1; da <= 1; da++) for (int db = -1; db <= 1; db++) {
                    int na = a + da, nb = b + db;
                    if (na >= 0 && nb >= 0 && na < c && nb < c) best = Math.max(best, next[na][nb]);
                }
                cur[a][b] = best + (a == b ? g[i][a] : g[i][a] + g[i][b]);
            }
            next = cur;
        }
        return next[0][c - 1];
    }

    public static void main(String[] args) {
        check(cherryPickup(new int[][]{{3, 1, 1}, {2, 5, 1}, {1, 5, 5}, {2, 1, 1}}), 24);
        check(cherryPickup(new int[][]{{1, 0, 0, 0, 0, 0, 1}, {2, 0, 0, 0, 0, 3, 0}, {2, 0, 9, 0, 0, 0, 0}, {0, 3, 0, 5, 4, 0, 0}, {1, 0, 2, 3, 0, 0, 6}}), 28);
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
