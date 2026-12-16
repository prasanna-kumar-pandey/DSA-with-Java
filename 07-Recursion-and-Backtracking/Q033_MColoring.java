/*
 * Problem   : M Coloring Problem
 * Sheets    : Striver A2Z #176 (Step 7.3: Trying out all Combos / Hard) · Love Babbar 450 #259 (BackTracking) · Love Babbar 450 #353 (Graph) · Love Babbar 450 #365 (Graph)
 * Practice  : https://takeuforward.org/data-structure/m-coloring-problem/
 *
 * QUESTION
 * Can the vertices of an undirected graph be coloured with at most m colours so that no edge joins two vertices of the same colour?
 *
 * APPROACH
 * Colour vertices one by one; for vertex v try colours 1..m that no already-coloured neighbour uses, recurse, and undo on failure.
 *
 * COMPLEXITY: Time O(mⁿ), Space O(n)
 *
 * Run: java Q033_MColoring.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_MColoring {
    static boolean solve(int v, List<List<Integer>> g, int[] color, int m) {
        if (v == g.size()) return true;
        for (int c = 1; c <= m; c++) {
            boolean ok = true;
            for (int u : g.get(v)) if (color[u] == c) { ok = false; break; }
            if (!ok) continue;
            color[v] = c;
            if (solve(v + 1, g, color, m)) return true;
            color[v] = 0;
        }
        return false;
    }

    static boolean graphColoring(int n, int[][] edges, int m) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i < n; i++) g.add(new ArrayList<>());
        for (int[] e : edges) { g.get(e[0]).add(e[1]); g.get(e[1]).add(e[0]); }
        return solve(0, g, new int[n], m);
    }

    public static void main(String[] args) {
        int[][] k4 = {{0, 1}, {1, 2}, {2, 3}, {3, 0}, {0, 2}};
        check(graphColoring(4, k4, 3), true);
        check(graphColoring(3, new int[][]{{0, 1}, {1, 2}, {0, 2}}, 2), false);
        check(graphColoring(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}}, 2), false);   // odd cycle needs 3
        check(graphColoring(5, new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 0}}, 3), true);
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
