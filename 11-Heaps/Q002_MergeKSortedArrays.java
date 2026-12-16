/*
 * Problem   : Merge “K” sorted arrays. [ IMP ]
 * Sheets    : Love Babbar 450 #316 (Heap)
 *
 * QUESTION
 * Merge k sorted arrays into one sorted array.
 *
 * APPROACH
 * Min-heap of (value, array, index) holding the next element of every array; pop the smallest and push its successor.
 *
 * COMPLEXITY: Time O(N log k) for N elements, Space O(k)
 *
 * Run: java Q002_MergeKSortedArrays.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q002_MergeKSortedArrays {
    static List<Integer> mergeKArrays(int[][] arrs) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < arrs.length; i++) if (arrs[i].length > 0) pq.offer(new int[]{arrs[i][0], i, 0});
        List<Integer> out = new ArrayList<>();
        while (!pq.isEmpty()) {
            int[] t = pq.poll();
            out.add(t[0]);
            if (t[2] + 1 < arrs[t[1]].length) pq.offer(new int[]{arrs[t[1]][t[2] + 1], t[1], t[2] + 1});
        }
        return out;
    }

    public static void main(String[] args) {
        check(mergeKArrays(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}), List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));
        check(mergeKArrays(new int[][]{{1, 2, 3, 4}, {2, 2, 3, 4}, {5, 5, 6, 6}, {7, 8, 9, 9}}), List.of(1, 2, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 8, 9, 9));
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
