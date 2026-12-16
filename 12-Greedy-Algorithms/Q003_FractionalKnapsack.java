/*
 * Problem   : Fractional Knapsack Problem
 * Sheets    : Striver A2Z #259 (Step 12.1: Easy Problems) · Love Babbar 450 #223 (Greedy)
 * Practice  : https://takeuforward.org/data-structure/fractional-knapsack-problem-greedy-approach/
 *
 * QUESTION
 * Items have values and weights; you may take fractions of items. Maximise the value that fits into capacity W.
 *
 * APPROACH
 * Sort by value/weight in decreasing order; take whole items while they fit, then the fitting fraction of the next one.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q003_FractionalKnapsack.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_FractionalKnapsack {
    static double fractionalKnapsack(int[] val, int[] wt, int cap) {
        Integer[] idx = new Integer[val.length];
        for (int i = 0; i < idx.length; i++) idx[i] = i;
        Arrays.sort(idx, (x, y) -> Double.compare((double) val[y] / wt[y], (double) val[x] / wt[x]));
        double total = 0;
        int left = cap;
        for (int i : idx) {
            if (wt[i] <= left) { total += val[i]; left -= wt[i]; }
            else { total += (double) val[i] * left / wt[i]; break; }
        }
        return total;
    }

    public static void main(String[] args) {
        checkNear(fractionalKnapsack(new int[]{60, 100, 120}, new int[]{10, 20, 30}, 50), 240.0);
        checkNear(fractionalKnapsack(new int[]{60, 100}, new int[]{10, 20}, 50), 160.0);
        checkNear(fractionalKnapsack(new int[]{500}, new int[]{30}, 10), 166.66666666666666);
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
