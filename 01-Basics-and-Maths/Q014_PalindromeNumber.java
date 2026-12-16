/*
 * Problem   : Check Palindrome
 * Sheets    : Striver A2Z #14 (Step 1.4: Know Basic Maths)
 * Practice  : https://leetcode.com/problems/palindrome-number/
 *
 * QUESTION
 * Return true if an integer reads the same forwards and backwards (negative numbers are not palindromes).
 *
 * APPROACH
 * Reverse only the second half of the number: keep moving digits from x to rev until rev ≥ x. Then x == rev (even length) or x == rev / 10 (odd length). No overflow is possible.
 *
 * COMPLEXITY: Time O(log n), Space O(1)
 *
 * Run: java Q014_PalindromeNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_PalindromeNumber {
    static boolean isPalindrome(int x) {
        if (x < 0 || (x % 10 == 0 && x != 0)) return false;
        int rev = 0;
        while (x > rev) {
            rev = rev * 10 + x % 10;
            x /= 10;
        }
        return x == rev || x == rev / 10;
    }

    public static void main(String[] args) {
        check(isPalindrome(121), true);
        check(isPalindrome(-121), false);
        check(isPalindrome(10), false);
        check(isPalindrome(0), true);
        check(isPalindrome(1221), true);
        check(isPalindrome(123), false);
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
