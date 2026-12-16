/*
 * Problem   : Kth smallest element in an array [use priority queue]
 * Sheets    : Striver A2Z #246 (Step 11.2: Medium Problems) · Love Babbar 450 #3 (Array) · Love Babbar 450 #315 (Heap)
 * Practice  : https://takeuforward.org/data-structure/kth-largest-smallest-element-in-an-array/
 *
 * QUESTION
 * Find the k-th smallest (and the k-th largest) element of an unsorted array.
 *
 * APPROACH
 * Max-heap of size k for the k-th smallest (mirror of the previous problem). Quickselect: partition around a random pivot and recurse into only the side that contains index k − 1 — O(n) on average.
 *
 * COMPLEXITY: Heap O(n log k); quickselect O(n) average
 *
 * Run: java Q009_KthSmallestElement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q009_KthSmallestElement {
    static int kthSmallestHeap(int[] a, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for (int x : a) { pq.offer(x); if (pq.size() > k) pq.poll(); }
        return pq.peek();
    }

    static final Random RND = new Random(5);

    static int quickSelect(int[] arr, int k) {                // k-th smallest, 1-based
        int[] a = arr.clone();
        int lo = 0, hi = a.length - 1, target = k - 1;
        while (true) {
            int p = lo + RND.nextInt(hi - lo + 1), pivot = a[p];
            int t = a[p]; a[p] = a[hi]; a[hi] = t;
            int store = lo;
            for (int i = lo; i < hi; i++) if (a[i] < pivot) { t = a[i]; a[i] = a[store]; a[store] = t; store++; }
            t = a[store]; a[store] = a[hi]; a[hi] = t;
            if (store == target) return a[store];
            if (store < target) lo = store + 1; else hi = store - 1;
        }
    }

    static int kthLargest(int[] a, int k) { return quickSelect(a, a.length - k + 1); }

    public static void main(String[] args) {
        int[] a = {7, 10, 4, 3, 20, 15};
        check(kthSmallestHeap(a, 3), 7);
        check(quickSelect(a, 3), 7);
        check(kthLargest(a, 2), 15);
        check(quickSelect(new int[]{7, 10, 4, 20, 15}, 4), 15);
        Random r = new Random(2);
        for (int t = 0; t < 200; t++) {
            int[] x = r.ints(r.nextInt(30) + 1, 0, 20).toArray(), s = x.clone();
            Arrays.sort(s);
            int k = r.nextInt(x.length) + 1;
            if (quickSelect(x, k) != s[k - 1] || kthSmallestHeap(x, k) != s[k - 1]) throw new AssertionError();
        }
        System.out.println("  200 random arrays match sorting   [OK]");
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
