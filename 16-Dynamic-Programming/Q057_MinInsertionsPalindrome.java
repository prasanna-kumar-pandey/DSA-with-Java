/*
 * Problem   : Minimum insertions to make string palindrome | DP-29
 * Sheets    : Striver A2Z #411 (Step 16.5: DP on Strings)
 * Practice  : https://leetcode.com/problems/minimum-insertion-steps-to-make-a-string-palindrome/
 *
 * QUESTION
 * Return the minimum number of insertions to make a string a palindrome.
 *
 * APPROACH
 * Keep the longest palindromic subsequence untouched and insert a mirror for every other character: n − LPS.
 *
 * COMPLEXITY: Time O(n²), Space O(n)
 *
 * Run: java Q057_MinInsertionsPalindrome.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q057_MinInsertionsPalindrome {
    static int minInsertions(String s) {
        String r = new StringBuilder(s).reverse().toString();
        int n = s.length();
        int[] prev = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int[] cur = new int[n + 1];
            for (int j = 1; j <= n; j++) cur[j] = s.charAt(i - 1) == r.charAt(j - 1) ? prev[j - 1] + 1 : Math.max(prev[j], cur[j - 1]);
            prev = cur;
        }
        return n - prev[n];
    }

    public static void main(String[] args) {
        check(minInsertions("zzazz"), 0);
        check(minInsertions("mbadm"), 2);
        check(minInsertions("leetcode"), 5);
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
