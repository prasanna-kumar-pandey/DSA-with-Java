/*
 * Problem   : Water Connection Problem
 * Sheets    : Love Babbar 450 #222 (Greedy)
 *
 * QUESTION
 * Houses are joined by one-way pipes (each house has at most one pipe in and one pipe out, with a diameter). Install a tank at every house with an outgoing but no incoming pipe and a tap at the end of its chain. Report (tank, tap, minimum diameter on the chain), ordered by tank.
 *
 * APPROACH
 * Record each house's outgoing pipe and whether it has an incoming one. For every house with out but no in, follow the chain to the end tracking the minimum diameter.
 *
 * COMPLEXITY: Time O(n + p), Space O(n)
 *
 * Run: java Q004_WaterConnection.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_WaterConnection {
    static List<List<Integer>> solve(int n, int[] a, int[] b, int[] d) {
        int[] to = new int[n + 1], dia = new int[n + 1];
        boolean[] hasIn = new boolean[n + 1];
        for (int i = 0; i < a.length; i++) { to[a[i]] = b[i]; dia[a[i]] = d[i]; hasIn[b[i]] = true; }
        List<List<Integer>> res = new ArrayList<>();
        for (int h = 1; h <= n; h++) {
            if (hasIn[h] || to[h] == 0) continue;
            int cur = h, min = Integer.MAX_VALUE;
            while (to[cur] != 0) { min = Math.min(min, dia[cur]); cur = to[cur]; }
            res.add(List.of(h, cur, min));
        }
        return res;
    }

    public static void main(String[] args) {
        check(solve(9, new int[]{7, 5, 4, 2, 9, 3}, new int[]{4, 9, 6, 8, 7, 1}, new int[]{98, 72, 10, 22, 17, 66}),
              List.of(List.of(2, 8, 22), List.of(3, 1, 66), List.of(5, 6, 10)));
        check(solve(4, new int[]{1, 2, 3}, new int[]{2, 3, 4}, new int[]{60, 50, 70}), List.of(List.of(1, 4, 50)));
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
