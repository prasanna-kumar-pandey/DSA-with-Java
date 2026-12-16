/*
 * Problem   : Prim's Algorithm
 * Sheets    : Striver A2Z #370 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems) · Love Babbar 450 #348 (Graph)
 * Practice  : https://takeuforward.org/data-structure/prims-algorithm-minimum-spanning-tree-c-and-java-g-45/
 *
 * QUESTION
 * Find the weight of the minimum spanning tree (and its edges) with Prim's algorithm.
 *
 * APPROACH
 * Grow the tree from vertex 0: a min-heap holds (weight, vertex, parent) of candidate edges; take the lightest edge to an unvisited vertex, add it, and push that vertex's edges.
 *
 * COMPLEXITY: Time O(E log V), Space O(V + E)
 *
 * Run: java Q051_PrimsAlgorithm.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q051_PrimsAlgorithm {
    static int prim(int n, int[][] edges, List<int[]> mstEdges) {
        List<List<int[]>> g = weightedGraph(n, edges, false);
        boolean[] in = new boolean[n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, 0, -1});
        int total = 0;
        while (!pq.isEmpty()) {
            int[] t = pq.poll();
            if (in[t[1]]) continue;
            in[t[1]] = true;
            total += t[0];
            if (t[2] >= 0) mstEdges.add(new int[]{t[2], t[1]});
            for (int[] e : g.get(t[1])) if (!in[e[0]]) pq.offer(new int[]{e[1], e[0], t[1]});
        }
        return total;
    }

    public static void main(String[] args) {
        List<int[]> mst = new ArrayList<>();
        check(prim(5, new int[][]{{0, 1, 2}, {0, 3, 6}, {1, 2, 3}, {1, 3, 8}, {1, 4, 5}, {2, 4, 7}, {3, 4, 9}}, mst), 16);
        check(mst.size(), 4);
        check(prim(3, new int[][]{{0, 1, 5}, {1, 2, 3}, {0, 2, 1}}, new ArrayList<>()), 4);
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
