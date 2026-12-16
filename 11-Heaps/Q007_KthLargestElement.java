/*
 * Problem   : Kth largest element in an array [use priority queue]
 * Sheets    : Striver A2Z #245 (Step 11.2: Medium Problems) · Love Babbar 450 #314 (Heap)
 * Practice  : https://leetcode.com/problems/kth-largest-element-in-an-array/
 *
 * QUESTION
 * Return the k-th largest element of an array; also return the k largest elements (Love Babbar #314) in decreasing order.
 *
 * APPROACH
 * Min-heap of size k: push each element and pop when the size exceeds k. The heap then holds the k largest; its top is the k-th largest. (Quickselect gives O(n) average.)
 *
 * COMPLEXITY: Time O(n log k), Space O(k)
 *
 * Run: java Q007_KthLargestElement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_KthLargestElement {
    static int kthLargest(int[] a, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : a) { pq.offer(x); if (pq.size() > k) pq.poll(); }
        return pq.peek();
    }

    static List<Integer> kLargest(int[] a, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        for (int x : a) { pq.offer(x); if (pq.size() > k) pq.poll(); }
        List<Integer> res = new ArrayList<>(pq);
        res.sort(Collections.reverseOrder());
        return res;
    }

    public static void main(String[] args) {
        check(kthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2), 5);
        check(kthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4), 4);
        check(kLargest(new int[]{12, 5, 787, 1, 23}, 2), List.of(787, 23));
        check(kLargest(new int[]{1, 23, 12, 9, 30, 2, 50}, 3), List.of(50, 30, 23));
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
