/*
 * Problem   : Djisktra's Algorithm
 * Sheets    : Striver A2Z #358 (Step 15.4: Shortest Path Algorithms and Problems) · Striver A2Z #359 (Step 15.4: Shortest Path Algorithms and Problems) · Love Babbar 450 #341 (Graph)
 * Practice  : https://takeuforward.org/data-structure/g-35-print-shortest-path-dijkstras-algorithm/
 *
 * QUESTION
 * Shortest distances from a source in a graph with non-negative edge weights — and why a priority queue is used.
 *
 * APPROACH
 * Always settle the unsettled vertex with the smallest tentative distance (a min-heap of (dist, vertex)); relax its edges. Skip stale heap entries. Without the heap you pick the minimum by scanning: O(V²). With a heap each edge causes at most one push: O(E log V). A plain FIFO queue would also work but may re-process vertices many times.
 *
 * COMPLEXITY: Time O((V + E) log V), Space O(V + E)
 *
 * Run: java Q040_Dijkstra.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q040_Dijkstra {
    static int[] dijkstra(int n, int[][] edges, int src) {
        List<List<int[]>> g = weightedGraph(n, edges, false);
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        pq.offer(new int[]{0, src});
        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0], u = top[1];
            if (d > dist[u]) continue;
            for (int[] e : g.get(u)) {
                if (d + e[1] < dist[e[0]]) { dist[e[0]] = d + e[1]; pq.offer(new int[]{dist[e[0]], e[0]}); }
            }
        }
        return dist;
    }

    public static void main(String[] args) {
        check(dijkstra(3, new int[][]{{0, 1, 1}, {0, 2, 6}, {1, 2, 3}}, 2), new int[]{4, 3, 0});
        int[][] e = {{0, 1, 4}, {0, 7, 8}, {1, 2, 8}, {1, 7, 11}, {2, 3, 7}, {2, 8, 2}, {2, 5, 4}, {3, 4, 9}, {3, 5, 14}, {4, 5, 10}, {5, 6, 2}, {6, 7, 1}, {6, 8, 6}, {7, 8, 7}};
        check(dijkstra(9, e, 0), new int[]{0, 4, 12, 19, 21, 11, 9, 8, 14});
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
