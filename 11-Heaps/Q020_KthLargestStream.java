/*
 * Problem   : Kth largest element in a stream of running integers
 * Sheets    : Striver A2Z #254 (Step 11.3: Hard Problems)
 * Practice  : https://leetcode.com/problems/kth-largest-element-in-a-stream/
 *
 * QUESTION
 * Design a class that receives numbers one by one and returns the k-th largest number seen so far after each addition.
 *
 * APPROACH
 * Keep a min-heap of the k largest numbers; add, pop if size > k, return the top.
 *
 * COMPLEXITY: add O(log k), Space O(k)
 *
 * Run: java Q020_KthLargestStream.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_KthLargestStream {
    static class KthLargest {
        private final PriorityQueue<Integer> pq = new PriorityQueue<>();
        private final int k;
        KthLargest(int k, int[] nums) { this.k = k; for (int x : nums) add(x); }
        int add(int x) { pq.offer(x); if (pq.size() > k) pq.poll(); return pq.peek(); }
    }

    public static void main(String[] args) {
        KthLargest kl = new KthLargest(3, new int[]{4, 5, 8, 2});
        int[] out = {kl.add(3), kl.add(5), kl.add(10), kl.add(9), kl.add(4)};
        check(out, new int[]{4, 5, 5, 8, 8});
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
