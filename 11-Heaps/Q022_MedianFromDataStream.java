/*
 * Problem   : Find Median from Data Stream
 * Sheets    : Striver A2Z #256 (Step 11.3: Hard Problems) · Love Babbar 450 #322 (Heap)
 * Practice  : https://leetcode.com/problems/find-median-from-data-stream/
 *
 * QUESTION
 * Design a structure that adds numbers from a stream and returns the current median at any time.
 *
 * APPROACH
 * Two heaps: a max-heap for the smaller half and a min-heap for the larger half, balanced so the max-heap has the same size or one more. The median is the max-heap top or the average of both tops.
 *
 * COMPLEXITY: add O(log n), median O(1)
 *
 * Run: java Q022_MedianFromDataStream.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_MedianFromDataStream {
    static class MedianFinder {
        private final PriorityQueue<Integer> low = new PriorityQueue<>(Collections.reverseOrder()), high = new PriorityQueue<>();
        void addNum(int x) {
            low.offer(x);
            high.offer(low.poll());
            if (high.size() > low.size()) low.offer(high.poll());
        }
        double findMedian() { return low.size() > high.size() ? low.peek() : (low.peek() + (double) high.peek()) / 2; }
    }

    public static void main(String[] args) {
        MedianFinder m = new MedianFinder();
        m.addNum(1); m.addNum(2);
        checkNear(m.findMedian(), 1.5);
        m.addNum(3);
        checkNear(m.findMedian(), 2.0);
        MedianFinder g = new MedianFinder();
        double[] got = new double[4];
        int[] stream = {5, 15, 1, 3};
        for (int i = 0; i < 4; i++) { g.addNum(stream[i]); got[i] = g.findMedian(); }
        check(got, new double[]{5.0, 10.0, 5.0, 4.0});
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
