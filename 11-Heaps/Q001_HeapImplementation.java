/*
 * Problem   : Introduction to Priority Queues using Binary Heaps
 * Sheets    : Striver A2Z #241 (Step 11.1: Learning) · Striver A2Z #242 (Step 11.1: Learning) · Love Babbar 450 #311 (Heap) · Love Babbar 450 #312 (Heap)
 *
 * QUESTION
 * Implement a min-heap and a max-heap with an array (insert, peek, extract, heapify), and sort an array with heap sort.
 *
 * APPROACH
 * One class parameterised by a comparator sign. siftUp swaps with the parent while the order is violated; siftDown swaps with the better child. Heap sort: build a max-heap in place (O(n)), then repeatedly swap the root with the last element and sift down within the shrinking prefix.
 *
 * COMPLEXITY: insert/extract O(log n), build O(n), heap sort O(n log n) with O(1) extra space
 *
 * Run: java Q001_HeapImplementation.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_HeapImplementation {
    static class Heap {
        private int[] a = new int[4];
        private int size = 0;
        private final boolean minHeap;
        Heap(boolean minHeap) { this.minHeap = minHeap; }
        private boolean before(int x, int y) { return minHeap ? x < y : x > y; }
        private void swap(int i, int j) { int t = a[i]; a[i] = a[j]; a[j] = t; }
        void insert(int x) {
            if (size == a.length) a = Arrays.copyOf(a, size * 2);
            a[size] = x;
            int i = size++;
            while (i > 0 && before(a[i], a[(i - 1) / 2])) { swap(i, (i - 1) / 2); i = (i - 1) / 2; }
        }
        int peek() { return a[0]; }
        int extract() {
            int top = a[0];
            a[0] = a[--size];
            siftDown(0);
            return top;
        }
        private void siftDown(int i) {
            while (true) {
                int best = i, l = 2 * i + 1, r = l + 1;
                if (l < size && before(a[l], a[best])) best = l;
                if (r < size && before(a[r], a[best])) best = r;
                if (best == i) return;
                swap(i, best);
                i = best;
            }
        }
        int size() { return size; }
    }

    static void heapify(int[] a, int n, int i) {                          // max-heap sift down within a[0..n)
        while (true) {
            int big = i, l = 2 * i + 1, r = l + 1;
            if (l < n && a[l] > a[big]) big = l;
            if (r < n && a[r] > a[big]) big = r;
            if (big == i) return;
            int t = a[i]; a[i] = a[big]; a[big] = t;
            i = big;
        }
    }

    static void heapSort(int[] a) {
        for (int i = a.length / 2 - 1; i >= 0; i--) heapify(a, a.length, i);
        for (int end = a.length - 1; end > 0; end--) {
            int t = a[0]; a[0] = a[end]; a[end] = t;
            heapify(a, end, 0);
        }
    }

    public static void main(String[] args) {
        Heap min = new Heap(true), max = new Heap(false);
        for (int x : new int[]{5, 3, 8, 1, 9, 2}) { min.insert(x); max.insert(x); }
        check(min.peek(), 1);
        check(max.peek(), 9);
        StringBuilder sb = new StringBuilder();
        while (min.size() > 0) sb.append(min.extract()).append(' ');
        check(sb.toString().trim(), "1 2 3 5 8 9");
        int[] a = {12, 11, 13, 5, 6, 7};
        heapSort(a);
        check(a, new int[]{5, 6, 7, 11, 12, 13});
        Random r = new Random(1);
        for (int t = 0; t < 200; t++) {
            int[] x = r.ints(r.nextInt(50), -100, 100).toArray(), y = x.clone();
            heapSort(x);
            Arrays.sort(y);
            if (!Arrays.equals(x, y)) throw new AssertionError();
        }
        System.out.println("  200 random arrays heap-sorted correctly   [OK]");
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
