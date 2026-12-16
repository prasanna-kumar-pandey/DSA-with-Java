/*
 * Problem   : Network Delay time
 * Sheets    : Striver A2Z #363 (Step 15.4: Shortest Path Algorithms and Problems)
 * Practice  : https://leetcode.com/problems/network-delay-time/
 *
 * QUESTION
 * A signal is sent from node k through directed weighted edges. Return the time until all n nodes (1-based) receive it, or -1.
 *
 * APPROACH
 * Dijkstra from k; the answer is the maximum shortest distance (or -1 if any is unreachable).
 *
 * COMPLEXITY: Time O(E log V), Space O(V + E)
 *
 * Run: java Q044_NetworkDelayTime.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q044_NetworkDelayTime {
    static int networkDelayTime(int[][] times, int n, int k) {
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i <= n; i++) g.add(new ArrayList<>());
        for (int[] t : times) g.get(t[0]).add(new int[]{t[1], t[2]});
        int[] dist = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[]{0, k});
        while (!pq.isEmpty()) {
            int[] t = pq.poll();
            if (t[0] > dist[t[1]]) continue;
            for (int[] e : g.get(t[1])) if (t[0] + e[1] < dist[e[0]]) { dist[e[0]] = t[0] + e[1]; pq.offer(new int[]{dist[e[0]], e[0]}); }
        }
        int ans = 0;
        for (int i = 1; i <= n; i++) ans = Math.max(ans, dist[i]);
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }

    public static void main(String[] args) {
        check(networkDelayTime(new int[][]{{2, 1, 1}, {2, 3, 1}, {3, 4, 1}}, 4, 2), 2);
        check(networkDelayTime(new int[][]{{1, 2, 1}}, 2, 1), 1);
        check(networkDelayTime(new int[][]{{1, 2, 1}}, 2, 2), -1);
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
