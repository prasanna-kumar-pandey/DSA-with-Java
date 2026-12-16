/*
 * Problem   : Program for Shortest Job First (or SJF) CPU Scheduling
 * Sheets    : Striver A2Z #269 (Step 12.2: Medium/Hard) · Love Babbar 450 #239 (Greedy)
 *
 * QUESTION
 * Non-preemptive Shortest Job First CPU scheduling: all processes arrive at time 0 with given burst times. Return the average waiting time (floored).
 *
 * APPROACH
 * Run the shortest jobs first: sort the bursts; each job waits for the sum of the bursts before it.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q023_ShortestJobFirst.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q023_ShortestJobFirst {
    static long averageWaiting(int[] bursts) {
        int[] b = bursts.clone();
        Arrays.sort(b);
        long time = 0, wait = 0;
        for (int x : b) { wait += time; time += x; }
        return wait / b.length;
    }

    public static void main(String[] args) {
        check(averageWaiting(new int[]{4, 3, 7, 1, 2}), 4L);              // waits 0,1,3,6,10 -> 20/5
        check(averageWaiting(new int[]{1, 2, 3, 4}), 2L);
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
