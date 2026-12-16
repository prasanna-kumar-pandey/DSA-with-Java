/*
 * Problem   : Maximum point you can obtain from cards
 * Sheets    : Striver A2Z #236 (Step 10.1: Medium Problems)
 * Practice  : https://leetcode.com/problems/maximum-points-you-can-obtain-from-cards/
 *
 * QUESTION
 * Take exactly k cards, each from the left end or the right end of a row; maximise the total points.
 *
 * APPROACH
 * The taken cards are some i from the left and k − i from the right. Start with all k from the left and slide: remove one left card, add one right card, k times.
 *
 * COMPLEXITY: Time O(k), Space O(1)
 *
 * Run: java Q008_MaxPointsFromCards.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_MaxPointsFromCards {
    static int maxScore(int[] c, int k) {
        int sum = 0;
        for (int i = 0; i < k; i++) sum += c[i];
        int best = sum, n = c.length;
        for (int i = 1; i <= k; i++) {
            sum += c[n - i] - c[k - i];
            best = Math.max(best, sum);
        }
        return best;
    }

    public static void main(String[] args) {
        check(maxScore(new int[]{1, 2, 3, 4, 5, 6, 1}, 3), 12);
        check(maxScore(new int[]{2, 2, 2}, 2), 4);
        check(maxScore(new int[]{9, 7, 7, 9, 7, 7, 9}, 7), 55);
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
