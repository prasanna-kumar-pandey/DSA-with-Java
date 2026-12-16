/*
 * Problem   : Next Greater Element
 * Sheets    : Striver A2Z #211 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp]) · Love Babbar 450 #281 (Stacks & Queues)
 * Practice  : https://leetcode.com/problems/next-greater-element-i/
 *
 * QUESTION
 * For each element find the next greater element to its right (-1 if none). LeetCode 496 asks it for a subset nums1 of nums2.
 *
 * APPROACH
 * Scan from the right with a stack of candidates: pop everything ≤ current (they can never be the answer for elements further left); the top is the next greater; push the current.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q029_NextGreaterElement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q029_NextGreaterElement {
    static int[] nextGreater(int[] a) {
        int[] res = new int[a.length];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = a.length - 1; i >= 0; i--) {
            while (!st.isEmpty() && st.peek() <= a[i]) st.pop();
            res[i] = st.isEmpty() ? -1 : st.peek();
            st.push(a[i]);
        }
        return res;
    }

    static int[] nextGreaterSubset(int[] nums1, int[] nums2) {
        int[] ng = nextGreater(nums2);
        Map<Integer, Integer> m = new HashMap<>();
        for (int i = 0; i < nums2.length; i++) m.put(nums2[i], ng[i]);
        return Arrays.stream(nums1).map(m::get).toArray();
    }

    public static void main(String[] args) {
        check(nextGreater(new int[]{1, 3, 2, 4}), new int[]{3, 4, 4, -1});
        check(nextGreater(new int[]{6, 8, 0, 1, 3}), new int[]{8, -1, 1, 3, -1});
        check(nextGreaterSubset(new int[]{4, 1, 2}, new int[]{1, 3, 4, 2}), new int[]{-1, 3, -1});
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
