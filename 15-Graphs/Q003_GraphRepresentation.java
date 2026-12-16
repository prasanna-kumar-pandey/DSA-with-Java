/*
 * Problem   : Graph Representation | C++
 * Sheets    : Striver A2Z #330 (Step 15.1: Learning) · Striver A2Z #331 (Step 15.1: Learning) · Love Babbar 450 #329 (Graph) · Love Babbar 450 #330 (Graph)
 * Practice  : https://takeuforward.org/graph/graph-representation-in-c/
 *
 * QUESTION
 * Store a graph as an adjacency matrix and as an adjacency list (weighted and unweighted) in Java, and print it.
 *
 * APPROACH
 * Matrix: `int[n][n]`, set both [u][v] and [v][u] for undirected edges. List: `List<List<Integer>>`, or `List<List<int[]>>` with {neighbour, weight} pairs.
 *
 * COMPLEXITY: Matrix O(V²) space; list O(V + E)
 *
 * Run: java Q003_GraphRepresentation.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_GraphRepresentation {
    public static void main(String[] args) {
        int n = 4;
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {2, 3}};
        int[][] matrix = new int[n][n];
        for (int[] e : edges) { matrix[e[0]][e[1]] = 1; matrix[e[1]][e[0]] = 1; }
        check(matrix, new int[][]{{0, 1, 1, 0}, {1, 0, 1, 0}, {1, 1, 0, 1}, {0, 0, 1, 0}});
        List<List<Integer>> g = graph(n, edges, false);
        check(g, List.of(List.of(1, 2), List.of(0, 2), List.of(0, 1, 3), List.of(2)));
        List<List<int[]>> w = weightedGraph(3, new int[][]{{0, 1, 5}, {1, 2, 3}}, true);
        check(w.get(0).get(0), new int[]{1, 5});
        for (int u = 0; u < n; u++) System.out.println("  " + u + " -> " + g.get(u));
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
