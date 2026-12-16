/*
 * Problem   : Journey to the Moon
 * Sheets    : Love Babbar 450 #360 (Graph)
 *
 * QUESTION
 * (HackerRank) Astronauts are grouped into countries; given pairs of astronauts from the same country, count the pairs of astronauts from different countries.
 *
 * APPROACH
 * Countries are connected components (DSU). With component sizes s1, s2, …, the answer is Σ s_i · (astronauts counted before i), computed in one pass.
 *
 * COMPLEXITY: Time O(n + p · α(n)), Space O(n)
 *
 * Run: java Q014_JourneyToTheMoon.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_JourneyToTheMoon {
    static int[] parent;
    static int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }

    static long journeyToMoon(int n, int[][] pairs) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        for (int[] p : pairs) parent[find(p[0])] = find(p[1]);
        long[] size = new long[n];
        for (int i = 0; i < n; i++) size[find(i)]++;
        long ans = 0, before = 0;
        for (long s : size) if (s > 0) { ans += s * before; before += s; }
        return ans;
    }

    public static void main(String[] args) {
        check(journeyToMoon(5, new int[][]{{0, 1}, {2, 3}, {0, 4}}), 6L);
        check(journeyToMoon(4, new int[][]{{0, 2}}), 5L);
        check(journeyToMoon(100000, new int[][]{}), 4999950000L);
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
