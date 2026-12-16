/*
 * Problem   : Cycle Detection in unirected Graph (bfs)
 * Sheets    : Striver A2Z #339 (Step 15.2: Problems on BFS/DFS) · Striver A2Z #340 (Step 15.2: Problems on BFS/DFS) · Love Babbar 450 #334 (Graph)
 * Practice  : https://takeuforward.org/data-structure/detect-cycle-in-an-undirected-graph-using-bfs/
 *
 * QUESTION
 * Detect whether an undirected graph contains a cycle, with BFS and with DFS.
 *
 * APPROACH
 * During the traversal remember each vertex's parent. Meeting an already visited neighbour that is not the parent means a cycle. Run from every unvisited vertex (the graph may be disconnected).
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q017_CycleUndirected.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_CycleUndirected {
    static boolean bfsCycle(List<List<Integer>> g) {
        int n = g.size();
        int[] parent = new int[n];
        boolean[] vis = new boolean[n];
        for (int s = 0; s < n; s++) {
            if (vis[s]) continue;
            Deque<Integer> q = new ArrayDeque<>(List.of(s));
            vis[s] = true;
            parent[s] = -1;
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v : g.get(u)) {
                    if (!vis[v]) { vis[v] = true; parent[v] = u; q.offer(v); }
                    else if (v != parent[u]) return true;
                }
            }
        }
        return false;
    }

    static boolean dfs(int u, int parent, List<List<Integer>> g, boolean[] vis) {
        vis[u] = true;
        for (int v : g.get(u)) {
            if (!vis[v]) { if (dfs(v, u, g, vis)) return true; }
            else if (v != parent) return true;
        }
        return false;
    }

    static boolean dfsCycle(List<List<Integer>> g) {
        boolean[] vis = new boolean[g.size()];
        for (int s = 0; s < g.size(); s++) if (!vis[s] && dfs(s, -1, g, vis)) return true;
        return false;
    }

    public static void main(String[] args) {
        List<List<Integer>> cyc = graph(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 1}, {3, 4}}, false);
        List<List<Integer>> tree = graph(5, new int[][]{{0, 1}, {1, 2}, {1, 3}, {3, 4}}, false);
        check(bfsCycle(cyc), true);
        check(dfsCycle(cyc), true);
        check(bfsCycle(tree), false);
        check(dfsCycle(tree), false);
        check(dfsCycle(graph(4, new int[][]{{0, 1}, {2, 3}}, false)), false);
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
