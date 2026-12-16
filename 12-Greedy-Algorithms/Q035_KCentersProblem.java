/*
 * Problem   : K Centers Problem
 * Sheets    : Love Babbar 450 #249 (Greedy)
 *
 * QUESTION
 * Choose k of n cities as centres to minimise the largest distance from any city to its nearest centre (greedy 2-approximation; the exact problem is NP-hard).
 *
 * APPROACH
 * Farthest-first traversal: pick any city, then repeatedly pick the city farthest from the chosen centres. The resulting radius is at most twice the optimal radius (triangle inequality).
 *
 * COMPLEXITY: Time O(n·k), Space O(n)
 *
 * Run: java Q035_KCentersProblem.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_KCentersProblem {
    static int greedyRadius(int[][] d, int k) {
        int n = d.length;
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        int center = 0;
        for (int c = 0; c < k; c++) {
            for (int i = 0; i < n; i++) dist[i] = Math.min(dist[i], d[center][i]);
            int far = 0;
            for (int i = 0; i < n; i++) if (dist[i] > dist[far]) far = i;
            center = far;
        }
        return Arrays.stream(dist).max().getAsInt();
    }

    static int optimal(int[][] d, int k) {
        int n = d.length, best = Integer.MAX_VALUE;
        for (int m = 0; m < (1 << n); m++) {
            if (Integer.bitCount(m) != k) continue;
            int r = 0;
            for (int i = 0; i < n; i++) { int near = Integer.MAX_VALUE; for (int j = 0; j < n; j++) if ((m >> j & 1) == 1) near = Math.min(near, d[i][j]); r = Math.max(r, near); }
            best = Math.min(best, r);
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] d = {{0, 4, 8, 5}, {4, 0, 10, 7}, {8, 10, 0, 9}, {5, 7, 9, 0}};
        check(greedyRadius(d, 2), 5);
        Random r = new Random(18);
        for (int t = 0; t < 100; t++) {
            int n = 3 + r.nextInt(6);
            int[][] pts = new int[n][2];
            for (int[] p : pts) { p[0] = r.nextInt(50); p[1] = r.nextInt(50); }
            int[][] m = new int[n][n];
            for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) m[i][j] = Math.abs(pts[i][0] - pts[j][0]) + Math.abs(pts[i][1] - pts[j][1]);
            int k = 1 + r.nextInt(n - 1);
            if (greedyRadius(m, k) > 2 * optimal(m, k)) throw new AssertionError();
        }
        System.out.println("  greedy radius <= 2 x optimal on 100 random instances   [OK]");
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
