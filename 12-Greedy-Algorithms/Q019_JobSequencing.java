/*
 * Problem   : Job sequencing Problem
 * Sheets    : Striver A2Z #267 (Step 12.2: Medium/Hard) · Love Babbar 450 #220 (Greedy)
 * Practice  : https://takeuforward.org/data-structure/job-sequencing-problem/
 *
 * QUESTION
 * Each job takes one unit of time and has a deadline and a profit. Schedule jobs to maximise profit; return [number of jobs, total profit].
 *
 * APPROACH
 * Sort by profit descending; put each job in the latest free slot at or before its deadline (a disjoint-set "next free slot" makes it near O(n)).
 *
 * COMPLEXITY: Time O(n log n + n·α(n)), Space O(max deadline)
 *
 * Run: java Q019_JobSequencing.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_JobSequencing {
    static int[] parent;
    static int find(int x) { return parent[x] == x ? x : (parent[x] = find(parent[x])); }

    static int[] jobScheduling(int[] deadline, int[] profit) {
        int n = deadline.length, maxD = Arrays.stream(deadline).max().getAsInt();
        parent = new int[maxD + 1];
        for (int i = 0; i <= maxD; i++) parent[i] = i;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> profit[b] - profit[a]);
        int count = 0, total = 0;
        for (int i : idx) {
            int slot = find(deadline[i]);
            if (slot > 0) { count++; total += profit[i]; parent[slot] = slot - 1; }
        }
        return new int[]{count, total};
    }

    public static void main(String[] args) {
        check(jobScheduling(new int[]{4, 1, 1, 1}, new int[]{20, 10, 40, 30}), new int[]{2, 60});
        check(jobScheduling(new int[]{2, 1, 2, 1, 1}, new int[]{100, 19, 27, 25, 15}), new int[]{2, 127});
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
