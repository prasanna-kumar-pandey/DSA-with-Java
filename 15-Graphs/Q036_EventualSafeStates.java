/*
 * Problem   : Find eventual safe states
 * Sheets    : Striver A2Z #354 (Step 15.3: Topo Sort and Problems)
 * Practice  : https://leetcode.com/problems/find-eventual-safe-states/
 *
 * QUESTION
 * A node is safe if every path from it ends at a terminal node (no outgoing edges). Return all safe nodes in increasing order.
 *
 * APPROACH
 * Reverse the graph and run Kahn from the terminal nodes (out-degree 0 in the original): a node becomes safe when all its outgoing edges lead to safe nodes. Nodes on or leading into cycles never reach in-degree 0.
 *
 * COMPLEXITY: Time O(V + E), Space O(V + E)
 *
 * Run: java Q036_EventualSafeStates.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_EventualSafeStates {
    static List<Integer> eventualSafeNodes(int[][] g) {
        int n = g.length;
        List<List<Integer>> rev = new ArrayList<>();
        for (int i = 0; i < n; i++) rev.add(new ArrayList<>());
        int[] out = new int[n];
        for (int u = 0; u < n; u++) for (int v : g[u]) { rev.get(v).add(u); out[u]++; }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) if (out[i] == 0) q.offer(i);
        boolean[] safe = new boolean[n];
        while (!q.isEmpty()) {
            int u = q.poll();
            safe[u] = true;
            for (int p : rev.get(u)) if (--out[p] == 0) q.offer(p);
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) if (safe[i]) res.add(i);
        return res;
    }

    public static void main(String[] args) {
        check(eventualSafeNodes(new int[][]{{1, 2}, {2, 3}, {5}, {0}, {5}, {}, {}}), List.of(2, 4, 5, 6));
        check(eventualSafeNodes(new int[][]{{1, 2, 3, 4}, {1, 2}, {3, 4}, {0, 4}, {}}), List.of(4));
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
