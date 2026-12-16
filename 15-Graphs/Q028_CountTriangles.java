/*
 * Problem   : Number of Triangles in a Directed and Undirected Graph
 * Sheets    : Love Babbar 450 #370 (Graph)
 *
 * QUESTION
 * Count the triangles in an undirected graph and in a directed graph given as adjacency matrices.
 *
 * APPROACH
 * Check all triples (i, j, k). Every undirected triangle is counted 6 times (orderings) and every directed cycle i → j → k → i 3 times (rotations), so divide accordingly.
 *
 * COMPLEXITY: Time O(V³), Space O(1)
 *
 * Run: java Q028_CountTriangles.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q028_CountTriangles {
    static int countTriangles(int[][] g, boolean directed) {
        int n = g.length, c = 0;
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) for (int k = 0; k < n; k++)
            if (i != j && j != k && i != k && g[i][j] == 1 && g[j][k] == 1 && g[k][i] == 1) c++;
        return directed ? c / 3 : c / 6;
    }

    public static void main(String[] args) {
        check(countTriangles(new int[][]{{0, 1, 1, 0}, {1, 0, 1, 1}, {1, 1, 0, 1}, {0, 1, 1, 0}}, false), 2);
        check(countTriangles(new int[][]{{0, 0, 1, 0}, {1, 0, 0, 1}, {0, 1, 0, 0}, {0, 0, 1, 0}}, true), 2);
        int[][] k4 = {{0, 1, 1, 1}, {1, 0, 1, 1}, {1, 1, 0, 1}, {1, 1, 1, 0}};
        check(countTriangles(k4, false), 4);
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
