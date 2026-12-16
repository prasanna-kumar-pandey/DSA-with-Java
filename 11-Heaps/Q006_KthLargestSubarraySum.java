/*
 * Problem   : Kth largest sum continuous subarrays
 * Sheets    : Love Babbar 450 #318 (Heap)
 *
 * QUESTION
 * Find the k-th largest sum among all contiguous subarrays.
 *
 * APPROACH
 * Prefix sums give every subarray sum in O(1). Keep a min-heap of the k largest sums seen; its top is the answer.
 *
 * COMPLEXITY: Time O(n² log k), Space O(k)
 *
 * Run: java Q006_KthLargestSubarraySum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_KthLargestSubarraySum {
    static int kthLargest(int[] a, int k) {
        int n = a.length;
        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + a[i];
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int i = 0; i < n; i++)
            for (int j = i + 1; j <= n; j++) {
                pq.offer(pre[j] - pre[i]);
                if (pq.size() > k) pq.poll();
            }
        return pq.peek();
    }

    public static void main(String[] args) {
        check(kthLargest(new int[]{20, -5, -1}, 3), 14);
        check(kthLargest(new int[]{10, -10, 20, -40}, 6), -10);
        check(kthLargest(new int[]{3, 2, 1}, 1), 6);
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
