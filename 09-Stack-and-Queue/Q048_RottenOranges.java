/*
 * Problem   : Rotten Oranges
 * Sheets    : Striver A2Z #226 (Step 9.4: Implementation Problems) · Striver A2Z #337 (Step 15.2: Problems on BFS/DFS) · Love Babbar 450 #303 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/rotting-oranges/
 *
 * QUESTION
 * A grid has 0 (empty), 1 (fresh orange), 2 (rotten). Every minute, fresh oranges next to rotten ones rot. Return the minutes until no fresh orange remains, or -1 if impossible.
 *
 * APPROACH
 * Multi-source BFS: start with all rotten oranges in the queue at time 0; each BFS level is one minute. Count fresh oranges and decrease when they rot.
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n)
 *
 * Run: java Q048_RottenOranges.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q048_RottenOranges {
    static int orangesRotting(int[][] g) {
        int m = g.length, n = g[0].length, fresh = 0, minutes = 0;
        Deque<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) {
            if (g[i][j] == 2) q.offer(new int[]{i, j});
            else if (g[i][j] == 1) fresh++;
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!q.isEmpty() && fresh > 0) {
            for (int s = q.size(); s > 0; s--) {
                int[] c = q.poll();
                for (int[] d : dirs) {
                    int r = c[0] + d[0], col = c[1] + d[1];
                    if (r >= 0 && col >= 0 && r < m && col < n && g[r][col] == 1) { g[r][col] = 2; fresh--; q.offer(new int[]{r, col}); }
                }
            }
            minutes++;
        }
        return fresh == 0 ? minutes : -1;
    }

    public static void main(String[] args) {
        check(orangesRotting(new int[][]{{2, 1, 1}, {1, 1, 0}, {0, 1, 1}}), 4);
        check(orangesRotting(new int[][]{{2, 1, 1}, {0, 1, 1}, {1, 0, 1}}), -1);
        check(orangesRotting(new int[][]{{0, 2}}), 0);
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
