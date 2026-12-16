/*
 * Problem   : Check if given graph is tree or not.  [ IMP ]
 * Sheets    : Love Babbar 450 #188 (Binary Trees)
 *
 * QUESTION
 * Check whether an undirected graph is a tree (connected and acyclic).
 *
 * APPROACH
 * A tree on n vertices has exactly n − 1 edges and is connected. Check the edge count, then BFS from vertex 0 and verify every vertex is reached.
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q020_GraphIsTree.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_GraphIsTree {
    static boolean isTree(int n, int[][] edges) {
        if (edges.length != n - 1) return false;
        List<List<Integer>> g = graph(n, edges, false);
        boolean[] vis = new boolean[n];
        Deque<Integer> q = new ArrayDeque<>(List.of(0));
        vis[0] = true;
        int seen = 1;
        while (!q.isEmpty()) for (int v : g.get(q.poll())) if (!vis[v]) { vis[v] = true; seen++; q.offer(v); }
        return seen == n;
    }

    public static void main(String[] args) {
        check(isTree(5, new int[][]{{1, 0}, {0, 2}, {0, 3}, {3, 4}}), true);
        check(isTree(5, new int[][]{{1, 0}, {0, 2}, {2, 1}, {0, 3}, {3, 4}}), false);
        check(isTree(4, new int[][]{{0, 1}, {1, 2}, {0, 2}}), false);      // n-1 edges but a cycle and a lone vertex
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
