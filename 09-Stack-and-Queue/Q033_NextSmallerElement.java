/*
 * Problem   : Next Smaller Element
 * Sheets    : Striver A2Z #213 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp]) · Love Babbar 450 #310 (Stacks & Queues)
 *
 * QUESTION
 * For each element find the next smaller element to its right (-1 if none); also the previous smaller element to its left.
 *
 * APPROACH
 * Same monotonic stack with the comparison reversed: pop everything ≥ current.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q033_NextSmallerElement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_NextSmallerElement {
    static int[] nextSmaller(int[] a) {
        int[] res = new int[a.length];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = a.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() >= a[i]) st.pop();
            res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(a[i]);
        }
        return res;
    }

    static int[] previousSmaller(int[] a) {
        int[] res = new int[a.length];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < a.length; i++) {
            while (!st.isEmpty() && st.peek() >= a[i]) st.pop();
            res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(a[i]);
        }
        return res;
    }

    public static void main(String[] args) {
        check(nextSmaller(new int[]{4, 8, 5, 2, 25}), new int[]{2, 5, 2, -1, -1});
        check(nextSmaller(new int[]{13, 7, 6, 12}), new int[]{7, 6, -1, -1});
        check(previousSmaller(new int[]{1, 6, 4, 10, 2, 5}), new int[]{-1, 1, 1, 4, 1, 2});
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
