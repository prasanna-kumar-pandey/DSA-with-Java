/*
 * Problem   : Maximum sum of absolute difference of an array
 * Sheets    : Love Babbar 450 #236 (Greedy) · Love Babbar 450 #237 (Greedy)
 *
 * QUESTION
 * Arrange the numbers in a circle to maximise the sum of absolute differences of adjacent elements.
 *
 * APPROACH
 * Sort and interleave smallest and largest: a0, a(n−1), a1, a(n−2), … Every small number sits between large ones, which maximises the sum (each number contributes twice, with the right sign).
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q024_MaxSumAbsDifference.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_MaxSumAbsDifference {
    static long maxSum(int[] arr) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int n = a.length;
        int[] order = new int[n];
        for (int i = 0, l = 0, r = n - 1; i < n; i++) order[i] = i % 2 == 0 ? a[l++] : a[r--];
        long s = 0;
        for (int i = 0; i < n; i++) s += Math.abs(order[i] - order[(i + 1) % n]);
        return s;
    }

    static long best;

    static void brute(int[] a, int k) {
        if (k == a.length) { long s = 0; for (int i = 0; i < a.length; i++) s += Math.abs(a[i] - a[(i + 1) % a.length]); best = Math.max(best, s); return; }
        for (int i = k; i < a.length; i++) { int t = a[k]; a[k] = a[i]; a[i] = t; brute(a, k + 1); t = a[k]; a[k] = a[i]; a[i] = t; }
    }

    public static void main(String[] args) {
        check(maxSum(new int[]{4, 2, 1, 8}), 18L);
        check(maxSum(new int[]{1, 2, 4, 8}), 18L);
        Random r = new Random(17);
        for (int t = 0; t < 200; t++) {
            int[] a = r.ints(2 + r.nextInt(6), 0, 20).toArray();
            best = 0;
            brute(a.clone(), 0);
            if (maxSum(a) != best) throw new AssertionError(Arrays.toString(a));
        }
        System.out.println("  200 random arrays match the all-permutations brute force   [OK]");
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
