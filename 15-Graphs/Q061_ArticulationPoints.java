/*
 * Problem   : Articulation Point
 * Sheets    : Striver A2Z #381 (Step 15.6: Other Algorithms)
 * Practice  : https://takeuforward.org/data-structure/articulation-point-in-graph-g-56/
 *
 * QUESTION
 * Find all articulation points (vertices whose removal increases the number of components).
 *
 * APPROACH
 * Same tin/low DFS. A non-root u is an articulation point if some child v has low[v] ≥ tin[u]. The root is one if it has more than one DFS child.
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q061_ArticulationPoints.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q061_ArticulationPoints {
    static int timer;

    static void dfs(int u, int parent, List<List<Integer>> g, int[] tin, int[] low, boolean[] ap) {
        tin[u] = low[u] = ++timer;
        int children = 0;
        for (int v : g.get(u)) {
            if (v == parent) continue;
            if (tin[v] == 0) {
                dfs(v, u, g, tin, low, ap);
                low[u] = Math.min(low[u], low[v]);
                if (low[v] >= tin[u] && parent != -1) ap[u] = true;
                children++;
            } else low[u] = Math.min(low[u], tin[v]);
        }
        if (parent == -1 && children > 1) ap[u] = true;
    }

    static List<Integer> articulationPoints(int n, int[][] edges) {
        List<List<Integer>> g = graph(n, edges, false);
        int[] tin = new int[n], low = new int[n];
        boolean[] ap = new boolean[n];
        timer = 0;
        for (int i = 0; i < n; i++) if (tin[i] == 0) dfs(i, -1, g, tin, low, ap);
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) if (ap[i]) res.add(i);
        return res;
    }

    public static void main(String[] args) {
        check(articulationPoints(5, new int[][]{{0, 1}, {1, 4}, {2, 4}, {2, 3}, {3, 4}}), List.of(1, 4));
        check(articulationPoints(4, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 0}}), List.of());
        check(articulationPoints(3, new int[][]{{0, 1}, {1, 2}}), List.of(1));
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
