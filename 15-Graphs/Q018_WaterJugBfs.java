/*
 * Problem   : Water Jug problem using BFS
 * Sheets    : Love Babbar 450 #363 (Graph)
 *
 * QUESTION
 * Two jugs of capacities m and n (no markings). Operations: fill a jug, empty a jug, pour one into the other until one is empty or the other full. Find the minimum operations to get exactly d litres in either jug (-1 if impossible).
 *
 * APPROACH
 * BFS over states (a, b). Each state has six successors. The first state with a == d or b == d gives the answer. (It is possible only if d ≤ max(m, n) and d is a multiple of gcd(m, n).)
 *
 * COMPLEXITY: Time O(m·n), Space O(m·n)
 *
 * Run: java Q018_WaterJugBfs.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_WaterJugBfs {
    static int minSteps(int m, int n, int d) {
        int[][] dist = new int[m + 1][n + 1];
        for (int[] row : dist) Arrays.fill(row, -1);
        Deque<int[]> q = new ArrayDeque<>();
        q.offer(new int[]{0, 0});
        dist[0][0] = 0;
        while (!q.isEmpty()) {
            int[] s = q.poll();
            int a = s[0], b = s[1];
            if (a == d || b == d) return dist[a][b];
            int pourAB = Math.min(a, n - b), pourBA = Math.min(b, m - a);
            int[][] next = {{m, b}, {a, n}, {0, b}, {a, 0}, {a - pourAB, b + pourAB}, {a + pourBA, b - pourBA}};
            for (int[] t : next) if (dist[t[0]][t[1]] == -1) { dist[t[0]][t[1]] = dist[a][b] + 1; q.offer(t); }
        }
        return -1;
    }

    public static void main(String[] args) {
        check(minSteps(4, 3, 2), 4);
        check(minSteps(3, 5, 4), 6);
        check(minSteps(2, 4, 3), -1);                   // gcd(2,4) = 2 does not divide 3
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
