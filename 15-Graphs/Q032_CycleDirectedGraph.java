/*
 * Problem   : Cycle Detection in Directed Graph (DFS)
 * Sheets    : Striver A2Z #348 (Step 15.2: Problems on BFS/DFS) · Striver A2Z #351 (Step 15.3: Topo Sort and Problems) · Love Babbar 450 #333 (Graph)
 * Practice  : https://leetcode.com/problems/course-schedule-ii/discuss/293048/detecting-cycle-in-directed-graph-problem
 *
 * QUESTION
 * Detect a cycle in a directed graph, with DFS (path visiting) and with BFS (Kahn's algorithm).
 *
 * APPROACH
 * DFS: keep a "currently on the recursion path" array; reaching a vertex that is on the path is a back edge → cycle. BFS: run Kahn's topological sort; if fewer than V vertices are output, the rest lie on cycles.
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q032_CycleDirectedGraph.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_CycleDirectedGraph {
    static boolean dfs(int u, List<List<Integer>> g, int[] state) {       // 0 new, 1 on path, 2 done
        state[u] = 1;
        for (int v : g.get(u)) {
            if (state[v] == 1) return true;
            if (state[v] == 0 && dfs(v, g, state)) return true;
        }
        state[u] = 2;
        return false;
    }

    static boolean hasCycleDfs(List<List<Integer>> g) {
        int[] state = new int[g.size()];
        for (int i = 0; i < g.size(); i++) if (state[i] == 0 && dfs(i, g, state)) return true;
        return false;
    }

    static boolean hasCycleKahn(List<List<Integer>> g) {
        int n = g.size(), done = 0;
        int[] indeg = new int[n];
        for (List<Integer> nb : g) for (int v : nb) indeg[v]++;
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (indeg[i] == 0) q.offer(i);
        while (!q.isEmpty()) {
            int u = q.poll();
            done++;
            for (int v : g.get(u)) if (--indeg[v] == 0) q.offer(v);
        }
        return done < n;
    }

    public static void main(String[] args) {
        List<List<Integer>> cyc = graph(4, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 1}}, true);
        List<List<Integer>> dag = graph(4, new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}}, true);
        check(hasCycleDfs(cyc), true);
        check(hasCycleKahn(cyc), true);
        check(hasCycleDfs(dag), false);
        check(hasCycleKahn(dag), false);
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
