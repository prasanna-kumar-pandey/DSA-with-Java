/*
 * Problem   : Bipartite Graph (DFS)
 * Sheets    : Striver A2Z #347 (Step 15.2: Problems on BFS/DFS) · Love Babbar 450 #357 (Graph)
 * Practice  : https://leetcode.com/problems/is-graph-bipartite/
 *
 * QUESTION
 * Check whether a graph is bipartite (vertices can be coloured with two colours so every edge joins different colours).
 *
 * APPROACH
 * Colour each component with BFS/DFS alternating colours; a neighbour with the same colour means not bipartite (an odd cycle exists).
 *
 * COMPLEXITY: Time O(V + E), Space O(V)
 *
 * Run: java Q031_BipartiteGraph.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_BipartiteGraph {
    static boolean isBipartite(int[][] g) {
        int[] color = new int[g.length];
        for (int s = 0; s < g.length; s++) {
            if (color[s] != 0) continue;
            color[s] = 1;
            Deque<Integer> q = new ArrayDeque<>(List.of(s));
            while (!q.isEmpty()) {
                int u = q.poll();
                for (int v : g[u]) {
                    if (color[v] == 0) { color[v] = -color[u]; q.offer(v); }
                    else if (color[v] == color[u]) return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        check(isBipartite(new int[][]{{1, 2, 3}, {0, 2}, {0, 1, 3}, {0, 2}}), false);
        check(isBipartite(new int[][]{{1, 3}, {0, 2}, {1, 3}, {0, 2}}), true);
        check(isBipartite(new int[][]{{}, {2}, {1}}), true);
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
