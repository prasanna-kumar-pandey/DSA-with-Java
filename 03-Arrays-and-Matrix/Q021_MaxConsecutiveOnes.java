/*
 * Problem   : Maximum Consecutive Ones
 * Sheets    : Striver A2Z #48 (Step 3.1: Easy)
 * Practice  : https://leetcode.com/problems/max-consecutive-ones/
 *
 * QUESTION
 * Given a binary array, return the maximum number of consecutive 1s.
 *
 * APPROACH
 * Count the current run of 1s; reset to 0 at every 0; keep the best.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q021_MaxConsecutiveOnes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q021_MaxConsecutiveOnes {
    static int maxOnes(int[] a) {
        int best = 0, cur = 0;
        for (int x : a) {
            cur = x == 1 ? cur + 1 : 0;
            best = Math.max(best, cur);
        }
        return best;
    }

    public static void main(String[] args) {
        check(maxOnes(new int[]{1, 1, 0, 1, 1, 1}), 3);
        check(maxOnes(new int[]{1, 0, 1, 1, 0, 1}), 2);
        check(maxOnes(new int[]{0, 0}), 0);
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
