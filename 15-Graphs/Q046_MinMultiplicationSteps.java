/*
 * Problem   : Minimum steps to reach end from start by performing multiplication and mod operations with array elements
 * Sheets    : Striver A2Z #365 (Step 15.4: Shortest Path Algorithms and Problems)
 * Practice  : https://takeuforward.org/graph/g-39-minimum-multiplications-to-reach-end/
 *
 * QUESTION
 * Start from a number start; in one step multiply it by any number of an array and take the result mod 100000. Find the minimum steps to reach end (-1 if impossible).
 *
 * APPROACH
 * BFS over the 100000 possible states (all steps cost 1), with a distance array.
 *
 * COMPLEXITY: Time O(100000 · |arr|), Space O(100000)
 *
 * Run: java Q046_MinMultiplicationSteps.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q046_MinMultiplicationSteps {
    static int minimumMultiplications(int[] arr, int start, int end) {
        int mod = 100000;
        int[] dist = new int[mod];
        Arrays.fill(dist, -1);
        dist[start] = 0;
        Deque<Integer> q = new ArrayDeque<>(List.of(start));
        while (!q.isEmpty()) {
            int u = q.poll();
            if (u == end) return dist[u];
            for (int a : arr) {
                int v = (int) ((long) u * a % mod);
                if (dist[v] == -1) { dist[v] = dist[u] + 1; q.offer(v); }
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        check(minimumMultiplications(new int[]{2, 5, 7}, 3, 30), 2);
        check(minimumMultiplications(new int[]{3, 4, 65}, 7, 66175), 4);
        check(minimumMultiplications(new int[]{2}, 3, 3), 0);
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
