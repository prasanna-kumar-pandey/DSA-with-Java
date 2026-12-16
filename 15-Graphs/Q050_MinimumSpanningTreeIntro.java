/*
 * Problem   : Minimum Spanning Tree
 * Sheets    : Striver A2Z #369 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems)
 * Practice  : https://takeuforward.org/data-structure/minimum-spanning-tree-theory-g-44/
 *
 * QUESTION
 * What is a minimum spanning tree? Given a small weighted graph, find the MST weight by checking every spanning tree (to understand the definition), and compare with Kruskal.
 *
 * APPROACH
 * A spanning tree connects all V vertices with V − 1 edges and no cycle; the MST has the minimum total weight. Brute force: try every subset of V − 1 edges, keep those that connect the graph. Real algorithms (Prim, Kruskal) are greedy and O(E log V).
 *
 * COMPLEXITY: Brute force O(C(E, V−1) · V); MST algorithms O(E log V)
 *
 * Run: java Q050_MinimumSpanningTreeIntro.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q050_MinimumSpanningTreeIntro {
    static int find(int[] p, int x) { return p[x] == x ? x : (p[x] = find(p, p[x])); }

    static int bruteMst(int n, int[][] edges) {
        int best = Integer.MAX_VALUE, m = edges.length;
        for (int mask = 0; mask < (1 << m); mask++) {
            if (Integer.bitCount(mask) != n - 1) continue;
            int[] p = new int[n];
            for (int i = 0; i < n; i++) p[i] = i;
            int w = 0, joined = 0;
            for (int i = 0; i < m; i++) if ((mask >> i & 1) == 1) {
                int a = find(p, edges[i][0]), b = find(p, edges[i][1]);
                if (a != b) { p[a] = b; joined++; }
                w += edges[i][2];
            }
            if (joined == n - 1) best = Math.min(best, w);
        }
        return best;
    }

    static int kruskal(int n, int[][] edges) {
        int[][] e = edges.clone();
        Arrays.sort(e, (x, y) -> x[2] - y[2]);
        int[] p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        int w = 0;
        for (int[] x : e) { int a = find(p, x[0]), b = find(p, x[1]); if (a != b) { p[a] = b; w += x[2]; } }
        return w;
    }

    public static void main(String[] args) {
        int[][] e = {{0, 1, 2}, {0, 3, 6}, {1, 2, 3}, {1, 3, 8}, {1, 4, 5}, {2, 4, 7}, {3, 4, 9}};
        check(bruteMst(5, e), 16);
        check(kruskal(5, e), 16);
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
