/*
 * Problem   : First negative integer in every window of size “k”
 * Sheets    : Love Babbar 450 #305 (Stacks & Queues)
 *
 * QUESTION
 * For every window of size k print its first negative number (0 if none).
 *
 * APPROACH
 * Keep a deque of indexes of negative numbers inside the current window; drop indexes that slid out; the front is the answer.
 *
 * COMPLEXITY: Time O(n), Space O(k)
 *
 * Run: java Q032_FirstNegativeWindow.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q032_FirstNegativeWindow {
    static long[] firstNegative(long[] a, int k) {
        Deque<Integer> dq = new ArrayDeque<>();
        long[] res = new long[a.length - k + 1];
        for (int i = 0; i < a.length; i++) {
            if (a[i] < 0) dq.offer(i);
            if (!dq.isEmpty() && dq.peek() <= i - k) dq.poll();
            if (i >= k - 1) res[i - k + 1] = dq.isEmpty() ? 0 : a[dq.peek()];
        }
        return res;
    }

    public static void main(String[] args) {
        check(firstNegative(new long[]{-8, 2, 3, -6, 10}, 2), new long[]{-8, 0, -6, -6});
        check(firstNegative(new long[]{12, -1, -7, 8, -15, 30, 16, 28}, 3), new long[]{-1, -1, -7, -15, -15, 0});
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
