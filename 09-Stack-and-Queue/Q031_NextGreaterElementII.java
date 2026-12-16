/*
 * Problem   : Next Greater Element 2
 * Sheets    : Striver A2Z #212 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp])
 * Practice  : https://leetcode.com/problems/next-greater-element-ii/
 *
 * QUESTION
 * Next greater element in a circular array (after the last element comes the first).
 *
 * APPROACH
 * Simulate two passes: iterate i from 2n - 1 down to 0 using index i % n, with the same monotonic stack; record answers only in the first copy.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q031_NextGreaterElementII.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_NextGreaterElementII {
    static int[] nextGreaterCircular(int[] a) {
        int n = a.length;
        int[] res = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 2 * n - 1; i >= 0; i--) {
            int x = a[i % n];
            while (!st.isEmpty() && st.peek() <= x) st.pop();
            if (i < n) res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(x);
        }
        return res;
    }

    public static void main(String[] args) {
        check(nextGreaterCircular(new int[]{1, 2, 1}), new int[]{2, -1, 2});
        check(nextGreaterCircular(new int[]{1, 2, 3, 4, 3}), new int[]{2, 3, 4, -1, 4});
        check(nextGreaterCircular(new int[]{5, 4, 3, 2, 1}), new int[]{-1, 5, 5, 5, 5});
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
