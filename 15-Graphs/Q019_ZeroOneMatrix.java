/*
 * Problem   : 0/1 Matrix (Bfs Problem)
 * Sheets    : Striver A2Z #341 (Step 15.2: Problems on BFS/DFS) · Love Babbar 450 #304 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/01-matrix/
 *
 * QUESTION
 * For each cell of a binary matrix return the distance to the nearest 0 (Love Babbar: the distance of the nearest cell containing 1 — the same problem with the roles swapped).
 *
 * APPROACH
 * Multi-source BFS starting from all target cells at distance 0; the first time BFS reaches a cell gives its distance.
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n)
 *
 * Run: java Q019_ZeroOneMatrix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_ZeroOneMatrix {
    static int[][] nearest(int[][] mat, int target) {
        int m = mat.length, n = mat[0].length;
        int[][] dist = new int[m][n];
        Deque<int[]> q = new ArrayDeque<>();
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) {
            if (mat[i][j] == target) q.offer(new int[]{i, j}); else dist[i][j] = -1;
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!q.isEmpty()) {
            int[] c = q.poll();
            for (int[] d : dirs) {
                int r = c[0] + d[0], col = c[1] + d[1];
                if (r >= 0 && col >= 0 && r < m && col < n && dist[r][col] == -1) { dist[r][col] = dist[c[0]][c[1]] + 1; q.offer(new int[]{r, col}); }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        check(nearest(new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 1, 1}}, 0), new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 2, 1}});
        check(nearest(new int[][]{{0, 1, 1, 0}, {1, 1, 0, 0}, {0, 0, 1, 1}}, 1), new int[][]{{1, 0, 0, 1}, {0, 0, 1, 1}, {1, 1, 0, 0}});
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
