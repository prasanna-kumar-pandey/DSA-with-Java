/*
 * Problem   : Sliding Window maximum
 * Sheets    : Striver A2Z #223 (Step 9.4: Implementation Problems) · Love Babbar 450 #313 (Heap)
 * Practice  : https://leetcode.com/problems/sliding-window-maximum/
 *
 * QUESTION
 * Return the maximum of every window of size k.
 *
 * APPROACH
 * Monotonic deque of indexes with decreasing values: drop indexes that left the window from the front, drop smaller values from the back (they can never be a maximum again), push i; the front is the window maximum.
 *
 * COMPLEXITY: Time O(n), Space O(k)
 *
 * Run: java Q046_SlidingWindowMaximum.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q046_SlidingWindowMaximum {
    static int[] maxSlidingWindow(int[] a, int k) {
        int[] res = new int[a.length - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < a.length; i++) {
            if (!dq.isEmpty() && dq.peekFirst() <= i - k) dq.pollFirst();
            while (!dq.isEmpty() && a[dq.peekLast()] <= a[i]) dq.pollLast();
            dq.offerLast(i);
            if (i >= k - 1) res[i - k + 1] = a[dq.peekFirst()];
        }
        return res;
    }

    public static void main(String[] args) {
        check(maxSlidingWindow(new int[]{1, 3, -1, -3, 5, 3, 6, 7}, 3), new int[]{3, 3, 5, 5, 6, 7});
        check(maxSlidingWindow(new int[]{1}, 1), new int[]{1});
        check(maxSlidingWindow(new int[]{9, 8, 7, 6}, 2), new int[]{9, 8, 7});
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
