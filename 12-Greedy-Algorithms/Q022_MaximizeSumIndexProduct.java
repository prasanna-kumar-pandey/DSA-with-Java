/*
 * Problem   : Maximize the sum of arr[i]*i
 * Sheets    : Love Babbar 450 #235 (Greedy)
 *
 * QUESTION
 * Rearrange the array to maximise Σ a[i]·i (mod 1e9+7).
 *
 * APPROACH
 * By the rearrangement inequality the largest values should get the largest indexes: sort ascending.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q022_MaximizeSumIndexProduct.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_MaximizeSumIndexProduct {
    static long maxSum(int[] arr) {
        int[] a = arr.clone();
        Arrays.sort(a);
        long mod = 1_000_000_007L, s = 0;
        for (int i = 0; i < a.length; i++) s = (s + (long) a[i] * i) % mod;
        return s;
    }

    public static void main(String[] args) {
        check(maxSum(new int[]{3, 5, 6, 1}), 31L);
        check(maxSum(new int[]{19, 20}), 20L);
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
