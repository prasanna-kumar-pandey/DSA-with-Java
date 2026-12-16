/*
 * Problem   : Count all subsequences with sum K
 * Sheets    : Striver A2Z #163 (Step 7.2: Subsequences Pattern)
 *
 * QUESTION
 * Count the subsequences of an array of non-negative numbers whose sum equals K.
 *
 * APPROACH
 * Pick / not-pick returning counts. Because numbers are non-negative, a branch whose sum already exceeds K can be cut. (Step 16 turns this into DP: O(n·K).)
 *
 * COMPLEXITY: Time O(2ⁿ), Space O(n)
 *
 * Run: java Q019_CountSubsequencesSumK.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_CountSubsequencesSumK {
    static int count(int[] a, int i, int sum, int k) {
        if (sum > k) return 0;
        if (i == a.length) return sum == k ? 1 : 0;
        return count(a, i + 1, sum + a[i], k) + count(a, i + 1, sum, k);
    }

    public static void main(String[] args) {
        check(count(new int[]{4, 9, 2, 5, 1}, 0, 0, 10), 2);
        check(count(new int[]{2, 3, 5, 6, 8, 10}, 0, 0, 10), 3);
        check(count(new int[]{1, 2, 3, 4, 5}, 0, 0, 10), 3);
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
