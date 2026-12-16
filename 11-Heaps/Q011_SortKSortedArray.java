/*
 * Problem   : Sort K sorted array
 * Sheets    : Striver A2Z #247 (Step 11.2: Medium Problems)
 *
 * QUESTION
 * Every element is at most k positions away from its place in the sorted order. Sort the array efficiently.
 *
 * APPROACH
 * Min-heap of the next k + 1 elements: the smallest of them must be the next element of the sorted output.
 *
 * COMPLEXITY: Time O(n log k), Space O(k)
 *
 * Run: java Q011_SortKSortedArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_SortKSortedArray {
    static int[] sortK(int[] a, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int[] res = new int[a.length];
        int idx = 0;
        for (int x : a) {
            pq.offer(x);
            if (pq.size() > k) res[idx++] = pq.poll();
        }
        while (!pq.isEmpty()) res[idx++] = pq.poll();
        return res;
    }

    public static void main(String[] args) {
        check(sortK(new int[]{6, 5, 3, 2, 8, 10, 9}, 3), new int[]{2, 3, 5, 6, 8, 9, 10});
        check(sortK(new int[]{10, 9, 8, 7, 4, 70, 60, 50}, 4), new int[]{4, 7, 8, 9, 10, 50, 60, 70});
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
