/*
 * Problem   : Find the minimum and maximum amount to buy all N candies
 * Sheets    : Love Babbar 450 #228 (Greedy)
 *
 * QUESTION
 * For every candy bought you get up to K other candies free. Find the minimum and the maximum money needed to get all N candies.
 *
 * APPROACH
 * Sort. Minimum: buy the cheapest remaining candy and take the K most expensive ones free. Maximum: buy the most expensive and take the K cheapest free. Each purchase removes K + 1 candies.
 *
 * COMPLEXITY: Time O(n log n), Space O(1)
 *
 * Run: java Q010_CandyStoreMinMax.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_CandyStoreMinMax {
    static int[] candyStore(int[] p, int k) {
        int[] a = p.clone();
        Arrays.sort(a);
        int n = a.length, min = 0, max = 0;
        for (int i = 0, j = n - 1; i <= j; i++, j -= k) min += a[i];
        for (int j = n - 1, i = 0; i <= j; j--, i += k) max += a[j];
        return new int[]{min, max};
    }

    public static void main(String[] args) {
        check(candyStore(new int[]{3, 2, 1, 4}, 2), new int[]{3, 7});
        check(candyStore(new int[]{3, 2, 1, 4, 5}, 4), new int[]{1, 5});
        check(candyStore(new int[]{5, 1}, 0), new int[]{6, 6});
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
