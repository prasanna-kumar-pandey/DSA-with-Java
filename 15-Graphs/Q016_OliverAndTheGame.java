/*
 * Problem   : Oliver and the Game
 * Sheets    : Love Babbar 450 #362 (Graph)
 *
 * QUESTION
 * (HackerEarth) Houses form a tree rooted at the King's mansion (1). Bob hides at X, Oliver starts at Y. Query "0 X Y": Oliver moves towards the mansion — can he find Bob (is X on the path from Y to the root)? Query "1 X Y": he moves away from the mansion — is X in the subtree of Y?
 *
 * APPROACH
 * One DFS records entry/exit times. "u is an ancestor of v" ⇔ in[u] ≤ in[v] and out[v] ≤ out[u]. Type 0 asks whether X is an ancestor of Y; type 1 whether Y is an ancestor of X. Each query is O(1).
 *
 * COMPLEXITY: Time O(n + q), Space O(n)
 *
 * Run: java Q016_OliverAndTheGame.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_OliverAndTheGame {
    static int timer;

    static void dfs(List<List<Integer>> g, int u, int p, int[] in, int[] out) {
        in[u] = ++timer;
        for (int v : g.get(u)) if (v != p) dfs(g, v, u, in, out);
        out[u] = ++timer;
    }

    static List<String> answer(int n, int[][] edges, int[][] queries) {
        List<List<Integer>> g = graph(n + 1, edges, false);
        int[] in = new int[n + 1], out = new int[n + 1];
        timer = 0;
        dfs(g, 1, 0, in, out);
        List<String> res = new ArrayList<>();
        for (int[] q : queries) {
            int a = q[0] == 0 ? q[1] : q[2], b = q[0] == 0 ? q[2] : q[1];       // is a an ancestor of b?
            res.add(in[a] <= in[b] && out[b] <= out[a] ? "YES" : "NO");
        }
        return res;
    }

    public static void main(String[] args) {
        int[][] e = {{1, 2}, {1, 3}, {2, 6}, {2, 7}, {6, 9}, {7, 8}, {3, 4}, {3, 5}};
        int[][] q = {{0, 2, 8}, {1, 2, 8}, {1, 6, 5}, {0, 6, 5}, {1, 9, 1}};
        check(answer(9, e, q), List.of("YES", "NO", "NO", "NO", "YES"));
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
