/*
 * Problem   : Vertex Cover Problem
 * Sheets    : Love Babbar 450 #368 (Graph)
 *
 * QUESTION
 * Find a minimum vertex cover (a smallest set of vertices touching every edge). The problem is NP-hard: show the exact search for small graphs and the classic 2-approximation.
 *
 * APPROACH
 * Exact: try subsets in increasing size (bitmask) until one covers every edge. Approximation: repeatedly take any uncovered edge and add both endpoints — the chosen edges form a matching, and any cover needs one endpoint of each, so the result is at most twice the optimum.
 *
 * COMPLEXITY: Exact O(2^n · E); approximation O(V + E)
 *
 * Run: java Q024_VertexCover.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_VertexCover {
    static int exact(int n, int[][] edges) {
        for (int size = 0; size <= n; size++)
            for (int mask = 0; mask < (1 << n); mask++) {
                if (Integer.bitCount(mask) != size) continue;
                boolean ok = true;
                for (int[] e : edges) if ((mask >> e[0] & 1) == 0 && (mask >> e[1] & 1) == 0) { ok = false; break; }
                if (ok) return size;
            }
        return n;
    }

    static int approx(int n, int[][] edges) {
        boolean[] in = new boolean[n];
        int size = 0;
        for (int[] e : edges) if (!in[e[0]] && !in[e[1]]) { in[e[0]] = in[e[1]] = true; size += 2; }
        return size;
    }

    public static void main(String[] args) {
        check(exact(3, new int[][]{{0, 1}, {1, 2}, {0, 2}}), 2);
        check(exact(5, new int[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}}), 1);
        int[][] g = {{0, 1}, {0, 2}, {1, 3}, {3, 4}, {4, 5}, {5, 6}};
        check(exact(7, g), 3);
        Random r = new Random(19);
        for (int t = 0; t < 100; t++) {
            int n = 2 + r.nextInt(8);
            List<int[]> es = new ArrayList<>();
            for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (r.nextInt(3) == 0) es.add(new int[]{i, j});
            int[][] e = es.toArray(new int[0][]);
            if (approx(n, e) > 2 * exact(n, e)) throw new AssertionError();
        }
        System.out.println("  approximation <= 2 x optimum on 100 random graphs   [OK]");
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
