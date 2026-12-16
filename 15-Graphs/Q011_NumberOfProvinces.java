/*
 * Problem   : Number of provinces (leetcode)
 * Sheets    : Striver A2Z #335 (Step 15.2: Problems on BFS/DFS)
 * Practice  : https://leetcode.com/problems/number-of-provinces/
 *
 * QUESTION
 * Given an adjacency matrix isConnected, count the provinces (connected components).
 *
 * APPROACH
 * DFS from each unvisited city over the matrix row.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q011_NumberOfProvinces.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_NumberOfProvinces {
    static void dfs(int[][] m, int u, boolean[] vis) {
        vis[u] = true;
        for (int v = 0; v < m.length; v++) if (m[u][v] == 1 && !vis[v]) dfs(m, v, vis);
    }

    static int findCircleNum(int[][] m) {
        boolean[] vis = new boolean[m.length];
        int c = 0;
        for (int i = 0; i < m.length; i++) if (!vis[i]) { c++; dfs(m, i, vis); }
        return c;
    }

    public static void main(String[] args) {
        check(findCircleNum(new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}), 2);
        check(findCircleNum(new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}), 3);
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
