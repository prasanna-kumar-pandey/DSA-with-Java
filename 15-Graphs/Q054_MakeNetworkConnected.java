/*
 * Problem   : Number of operations to make network connected
 * Sheets    : Striver A2Z #374 (Step 15.5: MinimumSpanningTree/Disjoint Set and Problems) · Love Babbar 450 #339 (Graph)
 * Practice  : https://leetcode.com/problems/number-of-operations-to-make-network-connected/
 *
 * QUESTION
 * n computers and cables (edges). You may move cables. Return the minimum moves to connect all computers, or -1 if there are too few cables.
 *
 * APPROACH
 * Need at least n − 1 cables. With DSU count components c; extra cables are plentiful, so the answer is c − 1.
 *
 * COMPLEXITY: Time O(E α(n)), Space O(n)
 *
 * Run: java Q054_MakeNetworkConnected.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q054_MakeNetworkConnected {
    static int[] parent;
    static int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }

    static int makeConnected(int n, int[][] cables) {
        if (cables.length < n - 1) return -1;
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        int components = n;
        for (int[] c : cables) { int a = find(c[0]), b = find(c[1]); if (a != b) { parent[a] = b; components--; } }
        return components - 1;
    }

    public static void main(String[] args) {
        check(makeConnected(4, new int[][]{{0, 1}, {0, 2}, {1, 2}}), 1);
        check(makeConnected(6, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}, {1, 3}}), 2);
        check(makeConnected(6, new int[][]{{0, 1}, {0, 2}, {0, 3}, {1, 2}}), -1);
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
