/*
 * Problem   : Minimum Step by Knight
 * Sheets    : Love Babbar 450 #336 (Graph)
 *
 * QUESTION
 * On an N×N board find the minimum number of knight moves from a start square to a target square (1-based coordinates).
 *
 * APPROACH
 * BFS over squares: every move costs 1, so the BFS level at which the target is reached is the answer.
 *
 * COMPLEXITY: Time O(N²), Space O(N²)
 *
 * Run: java Q002_KnightMinSteps.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_KnightMinSteps {
    static int minStepToReachTarget(int[] knight, int[] target, int n) {
        int[][] dist = new int[n + 1][n + 1];
        for (int[] row : dist) Arrays.fill(row, -1);
        int[] dr = {2, 1, -1, -2, -2, -1, 1, 2}, dc = {1, 2, 2, 1, -1, -2, -2, -1};
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(knight);
        dist[knight[0]][knight[1]] = 0;
        while (!q.isEmpty()) {
            int[] c = q.poll();
            if (c[0] == target[0] && c[1] == target[1]) return dist[c[0]][c[1]];
            for (int k = 0; k < 8; k++) {
                int r = c[0] + dr[k], col = c[1] + dc[k];
                if (r >= 1 && col >= 1 && r <= n && col <= n && dist[r][col] == -1) { dist[r][col] = dist[c[0]][c[1]] + 1; q.offer(new int[]{r, col}); }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        check(minStepToReachTarget(new int[]{4, 5}, new int[]{1, 1}, 6), 3);
        check(minStepToReachTarget(new int[]{1, 1}, new int[]{8, 8}, 8), 6);
        check(minStepToReachTarget(new int[]{1, 1}, new int[]{1, 1}, 3), 0);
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
