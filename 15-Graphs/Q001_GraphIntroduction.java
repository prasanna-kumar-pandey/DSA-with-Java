/*
 * Problem   : Graph and Types
 * Sheets    : Striver A2Z #329 (Step 15.1: Learning)
 * Practice  : https://takeuforward.org/graph/introduction-to-graph/
 *
 * QUESTION
 * Learn graph vocabulary: vertices, edges, directed/undirected, weighted, path, cycle, degree (in/out degree), connected components; and the handshake fact that the sum of degrees in an undirected graph equals 2·E.
 *
 * APPROACH
 * Compute degrees from an edge list and verify the handshake lemma; compute in/out degrees for a directed graph.
 *
 * COMPLEXITY: O(V + E)
 *
 * Run: java Q001_GraphIntroduction.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_GraphIntroduction {
    public static void main(String[] args) {
        int n = 5;
        int[][] edges = {{0, 1}, {0, 2}, {1, 2}, {2, 3}, {3, 4}};
        int[] deg = new int[n];
        for (int[] e : edges) { deg[e[0]]++; deg[e[1]]++; }
        check(deg, new int[]{2, 2, 3, 2, 1});
        check(Arrays.stream(deg).sum(), 2 * edges.length);              // handshake lemma
        int[] in = new int[n], out = new int[n];
        for (int[] e : edges) { out[e[0]]++; in[e[1]]++; }           // the same edges read as directed u -> v
        check(in, new int[]{0, 1, 2, 1, 1});
        check(out, new int[]{2, 1, 1, 1, 0});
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
