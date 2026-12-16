/*
 * Problem   : Two Clique Problem
 * Sheets    : Love Babbar 450 #372 (Graph)
 *
 * QUESTION
 * Can the vertices of an undirected graph be split into two sets so that each set is a clique?
 *
 * APPROACH
 * Two vertices in the same set must be adjacent; so non-adjacent vertices must be in different sets. That is exactly: the complement graph is bipartite. Build the complement and 2-colour it with BFS.
 *
 * COMPLEXITY: Time O(V²), Space O(V²)
 *
 * Run: java Q030_TwoCliqueProblem.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_TwoCliqueProblem {
    static boolean canBeDividedInTwoCliques(int[][] g) {
        int n = g.length;
        int[] color = new int[n];
        for (int s = 0; s < n; s++) {
            if (color[s] != 0) continue;
            color[s] = 1;
            Deque<Integer> q = new ArrayDeque<>(List.of(s));
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v = 0; v < n; v++) {
                    if (v == u || g[u][v] == 1) continue;                 // edge in the complement
                    if (color[v] == 0) { color[v] = -color[u]; q.offer(v); }
                    else if (color[v] == color[u]) return false;
                }
            }
        }
        return true;
    }

    static int[][] matrix(int n, int[][] edges) { int[][] m = new int[n][n]; for (int[] e : edges) m[e[0]][e[1]] = m[e[1]][e[0]] = 1; return m; }

    public static void main(String[] args) {
        check(canBeDividedInTwoCliques(matrix(5, new int[][]{{0, 1}, {0, 2}, {1, 2}, {3, 4}, {2, 3}})), true);
        check(canBeDividedInTwoCliques(matrix(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}})), false);  // complement of C5 is C5
        check(canBeDividedInTwoCliques(matrix(3, new int[][]{{0, 1}})), true);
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
