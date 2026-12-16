/*
 * Problem   : Minimum swaps required bring elements less equal K together
 * Sheets    : Love Babbar 450 #33 (Array)
 *
 * QUESTION
 * Return the minimum number of swaps needed to bring all elements ≤ k together.
 *
 * APPROACH
 * Let `good` be the count of elements ≤ k; they must end up in some window of that size. The swaps needed for a window = number of "bad" elements (> k) inside it. Slide the window and take the minimum.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q022_MinSwapsBringTogether.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q022_MinSwapsBringTogether {
    static int minSwap(int[] a, int k) {
        int good = 0;
        for (int x : a) if (x <= k) good++;
        int bad = 0;
        for (int i = 0; i < good; i++) if (a[i] > k) bad++;
        int best = bad;
        for (int i = good; i < a.length; i++) {
            if (a[i - good] > k) bad--;
            if (a[i] > k) bad++;
            best = Math.min(best, bad);
        }
        return best;
    }

    public static void main(String[] args) {
        check(minSwap(new int[]{2, 1, 5, 6, 3}, 3), 1);
        check(minSwap(new int[]{2, 7, 9, 5, 8, 7, 4}, 5), 2);
        check(minSwap(new int[]{9, 9, 9}, 5), 0);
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
