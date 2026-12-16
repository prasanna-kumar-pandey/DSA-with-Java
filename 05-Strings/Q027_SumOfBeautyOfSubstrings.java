/*
 * Problem   : Sum of Beauty of all substring
 * Sheets    : Striver A2Z #121 (Step 5.2: Medium String Problems)
 * Practice  : https://leetcode.com/problems/sum-of-beauty-of-all-substrings/
 *
 * QUESTION
 * The beauty of a string is (highest letter frequency − lowest non-zero letter frequency). Return the sum of the beauty of all substrings.
 *
 * APPROACH
 * Fix the start i and extend the end j, updating a frequency array of 26; compute max and min non-zero counts each time (26 steps).
 *
 * COMPLEXITY: Time O(26·n²), Space O(1)
 *
 * Run: java Q027_SumOfBeautyOfSubstrings.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q027_SumOfBeautyOfSubstrings {
    static int beautySum(String s) {
        int total = 0;
        for (int i = 0; i < s.length(); i++) {
            int[] f = new int[26];
            for (int j = i; j < s.length(); j++) {
                f[s.charAt(j) - 'a']++;
                int mx = 0, mn = Integer.MAX_VALUE;
                for (int c : f) if (c > 0) { mx = Math.max(mx, c); mn = Math.min(mn, c); }
                total += mx - mn;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        check(beautySum("aabcb"), 5);
        check(beautySum("aabcbaa"), 17);
        check(beautySum("abc"), 0);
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
