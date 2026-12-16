/*
 * Problem   : Sum of subarray minimum
 * Sheets    : Striver A2Z #216 (Step 9.3: Monotonic Stack/Queue Problems [VVV. Imp])
 * Practice  : https://leetcode.com/problems/sum-of-subarray-minimums/
 *
 * QUESTION
 * Return the sum of min(subarray) over all subarrays, modulo 1e9+7.
 *
 * APPROACH
 * Contribution: a[i] is the minimum of left[i] × right[i] subarrays, where left = distance to the previous smaller element and right = distance to the next smaller-or-equal element (the asymmetric ≤ avoids counting equal values twice).
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q039_SumSubarrayMinimums.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q039_SumSubarrayMinimums {
    static int sumSubarrayMins(int[] a) {
        int n = a.length;
        int[] left = new int[n], right = new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && a[st.peek()] > a[i]) st.pop();
            left[i] = st.isEmpty() ? i + 1 : i - st.peek();
            st.push(i);
        }
        st.clear();
        for (int i = n - 1; i >= 0; i--) {
            while (!st.isEmpty() && a[st.peek()] >= a[i]) st.pop();
            right[i] = st.isEmpty() ? n - i : st.peek() - i;
            st.push(i);
        }
        long sum = 0, mod = 1_000_000_007;
        for (int i = 0; i < n; i++) sum = (sum + (long) a[i] * left[i] % mod * right[i]) % mod;
        return (int) sum;
    }

    public static void main(String[] args) {
        check(sumSubarrayMins(new int[]{3, 1, 2, 4}), 17);
        check(sumSubarrayMins(new int[]{11, 81, 94, 43, 3}), 444);
        check(sumSubarrayMins(new int[]{2, 2, 2}), 12);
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
