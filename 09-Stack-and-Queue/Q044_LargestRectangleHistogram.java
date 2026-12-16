/*
 * Problem   : Largest rectangle in a histogram
 * Sheets    : Striver A2Z #221 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp]) · Love Babbar 450 #289 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/largest-rectangle-in-histogram/
 *
 * QUESTION
 * Find the area of the largest rectangle in a histogram.
 *
 * APPROACH
 * For each bar, the widest rectangle of its height spans from the previous smaller bar to the next smaller bar. One pass with an increasing stack of indexes: when a smaller bar arrives, pop bars and compute their areas (the new index is their next smaller, the new stack top their previous smaller). A sentinel height 0 at the end flushes the stack.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q044_LargestRectangleHistogram.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q044_LargestRectangleHistogram {
    static int largestRectangle(int[] h) {
        Deque<Integer> st = new ArrayDeque<>();
        int best = 0;
        for (int i = 0; i <= h.length; i++) {
            int cur = i == h.length ? 0 : h[i];
            while (!st.isEmpty() && h[st.peek()] >= cur) {
                int height = h[st.pop()];
                int left = st.isEmpty() ? -1 : st.peek();
                best = Math.max(best, height * (i - left - 1));
            }
            st.push(i);
        }
        return best;
    }

    public static void main(String[] args) {
        check(largestRectangle(new int[]{2, 1, 5, 6, 2, 3}), 10);
        check(largestRectangle(new int[]{2, 4}), 4);
        check(largestRectangle(new int[]{6, 2, 5, 4, 5, 1, 6}), 12);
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
