/*
 * Problem   : Maximum difference of zeros and ones in binary string
 * Sheets    : Love Babbar 450 #406 (Dynamic Programming)
 *
 * QUESTION
 * Find the maximum of (number of 0s − number of 1s) over all substrings of a binary string; -1 if the string is all 1s.
 *
 * APPROACH
 * Map '0' → +1 and '1' → −1; the answer is the maximum subarray sum (Kadane).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q036_MaxDifferenceZerosOnes.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q036_MaxDifferenceZerosOnes {
    static int maxSubstring(String s) {
        int best = Integer.MIN_VALUE, cur = 0;
        for (char c : s.toCharArray()) {
            cur = Math.max(c == '0' ? 1 : -1, cur + (c == '0' ? 1 : -1));
            best = Math.max(best, cur);
        }
        return best < 0 ? -1 : best;
    }

    public static void main(String[] args) {
        check(maxSubstring("11000010001"), 6);
        check(maxSubstring("111111"), -1);
        check(maxSubstring("0"), 1);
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
