/*
 * Problem   : Disjoint Set [Union by Rank]
 * Sheets    : Striver A2Z #371 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems) · Striver A2Z #372 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems)
 * Practice  : https://takeuforward.org/data-structure/disjoint-set-union-by-rank-union-by-size-path-compression-g-46/
 *
 * QUESTION
 * Implement a Disjoint Set Union (union-find) with path compression, using union by rank and union by size.
 *
 * APPROACH
 * find(x) follows parents to the root and compresses the path. Union by rank attaches the shorter tree under the taller; union by size attaches the smaller set under the larger. Both keep trees shallow, giving nearly O(1) amortised operations (inverse Ackermann).
 *
 * COMPLEXITY: O(α(n)) per operation
 *
 * Run: java Q052_DisjointSet.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q052_DisjointSet {
    static class DSU {
        final int[] parent, rank, size;
        DSU(int n) {
            parent = new int[n]; rank = new int[n]; size = new int[n];
            for (int i = 0; i < n; i++) { parent[i] = i; size[i] = 1; }
        }
        int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }
        boolean unionByRank(int a, int b) {
            a = find(a); b = find(b);
            if (a == b) return false;
            if (rank[a] < rank[b]) { int t = a; a = b; b = t; }
            parent[b] = a;
            if (rank[a] == rank[b]) rank[a]++;
            return true;
        }
        boolean unionBySize(int a, int b) {
            a = find(a); b = find(b);
            if (a == b) return false;
            if (size[a] < size[b]) { int t = a; a = b; b = t; }
            parent[b] = a;
            size[a] += size[b];
            return true;
        }
    }

    public static void main(String[] args) {
        DSU d = new DSU(7);
        d.unionByRank(0, 1); d.unionByRank(1, 2); d.unionByRank(3, 4); d.unionByRank(5, 6); d.unionByRank(3, 5);
        check(d.find(2) == d.find(0), true);
        check(d.find(6) == d.find(4), true);
        check(d.find(0) == d.find(6), false);
        DSU s = new DSU(5);
        s.unionBySize(0, 1); s.unionBySize(2, 3); s.unionBySize(1, 3);
        check(s.size[s.find(0)], 4);
        check(s.unionBySize(0, 2), false);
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
