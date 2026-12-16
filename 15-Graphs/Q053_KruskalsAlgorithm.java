/*
 * Problem   : Kruskal's Algorithm
 * Sheets    : Striver A2Z #373 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems) · Love Babbar 450 #347 (Graph)
 * Practice  : https://takeuforward.org/data-structure/kruskals-algorithm-minimum-spanning-tree-g-47/
 *
 * QUESTION
 * Find the minimum spanning tree weight with Kruskal's algorithm.
 *
 * APPROACH
 * Sort edges by weight; take an edge if it joins two different components (checked with DSU), until V − 1 edges are taken.
 *
 * COMPLEXITY: Time O(E log E), Space O(V)
 *
 * Run: java Q053_KruskalsAlgorithm.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q053_KruskalsAlgorithm {
    static int[] parent;
    static int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }

    static int kruskal(int n, int[][] edges) {
        int[][] e = edges.clone();
        Arrays.sort(e, (a, b) -> a[2] - b[2]);
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        int total = 0, used = 0;
        for (int[] x : e) {
            int a = find(x[0]), b = find(x[1]);
            if (a == b) continue;
            parent[a] = b;
            total += x[2];
            if (++used == n - 1) break;
        }
        return total;
    }

    public static void main(String[] args) {
        check(kruskal(5, new int[][]{{0, 1, 2}, {0, 3, 6}, {1, 2, 3}, {1, 3, 8}, {1, 4, 5}, {2, 4, 7}, {3, 4, 9}}), 16);
        check(kruskal(4, new int[][]{{0, 1, 10}, {0, 2, 6}, {0, 3, 5}, {1, 3, 15}, {2, 3, 4}}), 19);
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
