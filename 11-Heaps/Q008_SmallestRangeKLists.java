/*
 * Problem   : Smallest range in “K” Lists
 * Sheets    : Love Babbar 450 #321 (Heap)
 *
 * QUESTION
 * Find the smallest range [a, b] that includes at least one number from each of k sorted lists (ties: smaller a).
 *
 * APPROACH
 * Min-heap holding the current element of every list plus the current maximum. The range [heap min, max] covers all lists; improve it by advancing the list that holds the minimum, until some list runs out.
 *
 * COMPLEXITY: Time O(N log k), Space O(k)
 *
 * Run: java Q008_SmallestRangeKLists.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_SmallestRangeKLists {
    static int[] smallestRange(int[][] lists) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < lists.length; i++) { pq.offer(new int[]{lists[i][0], i, 0}); max = Math.max(max, lists[i][0]); }
        int[] best = {pq.peek()[0], max};
        while (true) {
            int[] t = pq.poll();
            if (max - t[0] < best[1] - best[0]) best = new int[]{t[0], max};
            if (t[2] + 1 == lists[t[1]].length) return best;
            int v = lists[t[1]][t[2] + 1];
            max = Math.max(max, v);
            pq.offer(new int[]{v, t[1], t[2] + 1});
        }
    }

    public static void main(String[] args) {
        check(smallestRange(new int[][]{{4, 7, 9, 12, 15}, {0, 8, 10, 14, 20}, {6, 12, 16, 30, 50}}), new int[]{6, 8});
        check(smallestRange(new int[][]{{4, 10, 15, 24, 26}, {0, 9, 12, 20}, {5, 18, 22, 30}}), new int[]{20, 24});
        check(smallestRange(new int[][]{{1, 2, 3}, {1, 2, 3}}), new int[]{1, 1});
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
