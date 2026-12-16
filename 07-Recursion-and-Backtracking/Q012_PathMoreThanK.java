/*
 * Problem   : Find if there is a path of more than k length from a source
 * Sheets    : Love Babbar 450 #268 (BackTracking) · Love Babbar 450 #364 (Graph)
 *
 * QUESTION
 * In a weighted undirected graph, is there a simple path from the source whose total weight is at least k?
 *
 * APPROACH
 * Backtracking DFS over simple paths with a visited array; return true as soon as the accumulated weight reaches k.
 *
 * COMPLEXITY: Time O(n!) worst, Space O(n)
 *
 * Run: java Q012_PathMoreThanK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_PathMoreThanK {
    static boolean dfs(List<List<int[]>> g, int u, int left, boolean[] vis) {
        if (left <= 0) return true;
        for (int[] e : g.get(u)) {
            if (vis[e[0]]) continue;
            vis[e[0]] = true;
            if (dfs(g, e[0], left - e[1], vis)) return true;
            vis[e[0]] = false;
        }
        return false;
    }

    static boolean pathMoreThanK(int n, int[][] edges, int src, int k) {
        boolean[] vis = new boolean[n];
        vis[src] = true;
        return dfs(weightedGraph(n, edges, false), src, k, vis);
    }

    public static void main(String[] args) {
        int[][] e = {{0, 1, 4}, {0, 7, 8}, {1, 2, 8}, {1, 7, 11}, {2, 3, 7}, {2, 8, 2}, {2, 5, 4}, {3, 4, 9}, {3, 5, 14}, {4, 5, 10}, {5, 6, 2}, {6, 7, 1}, {6, 8, 6}, {7, 8, 7}};
        check(pathMoreThanK(9, e, 0, 58), true);
        check(pathMoreThanK(9, e, 0, 62), false);
    }
    // ===== graph helpers: adjacency lists from an edge list =====
    static List<List<Integer>> graph(int n, int[][] edges, boolean directed) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); if (!directed) g.get(e[1]).add(e[0]); }
        return g;
    }
    static List<List<int[]>> weightedGraph(int n, int[][] edges, boolean directed) {   // edge = {u, v, weight}
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(new int[]{e[1], e[2]}); if (!directed) g.get(e[1]).add(new int[]{e[0], e[2]}); }
        return g;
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
