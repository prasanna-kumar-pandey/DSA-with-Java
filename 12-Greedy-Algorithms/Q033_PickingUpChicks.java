/*
 * Problem   : Picking Up Chicks
 * Sheets    : Love Babbar 450 #246 (Greedy)
 *
 * QUESTION
 * (Code Jam 2010) N chicks run right towards a barn at B at their own speeds; a faster chick behind a slower one must wait unless you lift the slower one over (a swap). Find the minimum swaps so at least K chicks reach the barn within T, or -1.
 *
 * APPROACH
 * Scan from the chick nearest the barn. A chick that could make it alone (X + V·T ≥ B) needs one swap for every slow chick in front of it that cannot make it. Take the first K capable chicks, summing their swaps.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q033_PickingUpChicks.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_PickingUpChicks {
    static int minSwaps(int k, int b, int t, int[] x, int[] v) {
        int slow = 0, reached = 0, swaps = 0;
        for (int i = x.length - 1; i >= 0 && reached < k; i--) {
            if ((long) x[i] + (long) v[i] * t >= b) { reached++; swaps += slow; }
            else slow++;
        }
        return reached >= k ? swaps : -1;
    }

    public static void main(String[] args) {
        check(minSwaps(3, 10, 5, new int[]{0, 2, 5, 6, 7}, new int[]{1, 1, 1, 1, 4}), 0);
        check(minSwaps(3, 10, 5, new int[]{0, 2, 3, 5, 7}, new int[]{2, 1, 1, 1, 4}), 2);
        check(minSwaps(3, 10, 5, new int[]{0, 2, 3, 4, 7}, new int[]{1, 1, 1, 1, 4}), -1);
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
