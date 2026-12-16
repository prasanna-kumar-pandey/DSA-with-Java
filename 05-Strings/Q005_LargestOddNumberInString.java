/*
 * Problem   : Largest odd number in a string
 * Sheets    : Striver A2Z #110 (Step 5.1: Basic and Easy String Problems)
 * Practice  : https://leetcode.com/problems/largest-odd-number-in-string/
 *
 * QUESTION
 * Given a numeric string, return the largest-valued odd number that is a non-empty substring, or "" if none exists.
 *
 * APPROACH
 * Any odd number ends with an odd digit, and the longest one starting at index 0 is the largest. So find the rightmost odd digit and return the prefix up to it.
 *
 * COMPLEXITY: Time O(n), Space O(1) extra
 *
 * Run: java Q005_LargestOddNumberInString.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q005_LargestOddNumberInString {
    static String largestOdd(String num) {
        for (int i = num.length() - 1; i >= 0; i--)
            if ((num.charAt(i) - '0') % 2 == 1) return num.substring(0, i + 1);
        return "";
    }

    public static void main(String[] args) {
        check(largestOdd("52"), "5");
        check(largestOdd("4206"), "");
        check(largestOdd("35427"), "35427");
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
