/*
 * Problem   : Minimum time taken by each job to be completed given by a Directed Acyclic Graph
 * Sheets    : Love Babbar 450 #343 (Graph)
 *
 * QUESTION
 * Jobs form a DAG of dependencies (u → v means v needs u). Each job takes one unit of time and independent jobs run in parallel. Find the earliest completion time of every job.
 *
 * APPROACH
 * Kahn's topological sort: jobs with in-degree 0 finish at time 1; when job u finishes, time[v] = max(time[v], time[u] + 1).
 *
 * COMPLEXITY: Time O(V + E), Space O(V + E)
 *
 * Run: java Q006_MinTimeJobsDag.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_MinTimeJobsDag {
    static int[] minimumTime(int n, int[][] edges) {
        List<List<Integer>> g = new ArrayList<>();
        for (int i = 0; i <= n; i++) g.add(new ArrayList<>());
        int[] indeg = new int[n + 1], time = new int[n + 1];
        for (int[] e : edges) { g.get(e[0]).add(e[1]); indeg[e[1]]++; }
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 1; i <= n; i++) if (indeg[i] == 0) { q.offer(i); time[i] = 1; }
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : g.get(u)) {
                time[v] = Math.max(time[v], time[u] + 1);
                if (--indeg[v] == 0) q.offer(v);
            }
        }
        return Arrays.copyOfRange(time, 1, n + 1);
    }

    public static void main(String[] args) {
        int[][] e = {{1, 3}, {1, 4}, {1, 5}, {2, 3}, {2, 8}, {2, 9}, {3, 6}, {4, 6}, {4, 8}, {5, 8}, {6, 7}, {7, 8}, {8, 10}};
        check(minimumTime(10, e), new int[]{1, 1, 2, 2, 2, 3, 4, 5, 2, 6});
        check(minimumTime(3, new int[][]{{1, 2}, {2, 3}}), new int[]{1, 2, 3});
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
