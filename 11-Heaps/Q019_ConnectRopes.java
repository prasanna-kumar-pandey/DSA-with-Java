/*
 * Problem   : Connect `n` ropes with minimal cost
 * Sheets    : Striver A2Z #253 (Step 11.3: Hard Problems) · Love Babbar 450 #250 (Greedy) · Love Babbar 450 #324 (Heap)
 *
 * QUESTION
 * Connecting two ropes of lengths a and b costs a + b. Connect all ropes into one with minimum total cost.
 *
 * APPROACH
 * Greedy (Huffman-like): always connect the two shortest ropes, using a min-heap, and push the result back.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q019_ConnectRopes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_ConnectRopes {
    static long minCost(int[] ropes) {
        PriorityQueue<Long> pq = new PriorityQueue<>();
        for (int r : ropes) pq.offer((long) r);
        long cost = 0;
        while (pq.size() > 1) {
            long s = pq.poll() + pq.poll();
            cost += s;
            pq.offer(s);
        }
        return cost;
    }

    public static void main(String[] args) {
        check(minCost(new int[]{4, 3, 2, 6}), 29L);
        check(minCost(new int[]{4, 2, 7, 6, 9}), 62L);
        check(minCost(new int[]{10}), 0L);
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
