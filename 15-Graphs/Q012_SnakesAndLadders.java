/*
 * Problem   : Snake and Ladders Problem
 * Sheets    : Love Babbar 450 #354 (Graph)
 *
 * QUESTION
 * On a board of cells 1..30 with snakes and ladders, find the minimum number of dice throws to go from cell 1 to cell 30.
 *
 * APPROACH
 * BFS over cells: from each cell try dice values 1–6, follow a snake or ladder if one starts at the landing cell. The BFS level at which cell 30 is reached is the answer.
 *
 * COMPLEXITY: Time O(N · 6), Space O(N)
 *
 * Run: java Q012_SnakesAndLadders.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q012_SnakesAndLadders {
    static int minThrow(int n, int[] jumps) {        // jumps = from1, to1, from2, to2, ...
        int[] move = new int[n + 1];
        for (int i = 0; i <= n; i++) move[i] = i;
        for (int i = 0; i < jumps.length; i += 2) move[jumps[i]] = jumps[i + 1];
        int[] dist = new int[n + 1];
        Arrays.fill(dist, -1);
        dist[1] = 0;
        Deque<Integer> q = new ArrayDeque<>(List.of(1));
        while (!q.isEmpty()) {
            int u = q.poll();
            if (u == n) return dist[u];
            for (int d = 1; d <= 6 && u + d <= n; d++) {
                int v = move[u + d];
                if (dist[v] == -1) { dist[v] = dist[u] + 1; q.offer(v); }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        check(minThrow(30, new int[]{3, 22, 5, 8, 11, 26, 20, 29, 17, 4, 19, 7, 27, 1, 21, 9}), 3);
        check(minThrow(30, new int[]{}), 5);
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
