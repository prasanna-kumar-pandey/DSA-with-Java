/*
 * Problem   : Check if a string is palindrome or not
 * Sheets    : Striver A2Z #26 (Step 1.5: Learn Basic Recursion) · Love Babbar 450 #48 (String)
 * Practice  : https://leetcode.com/problems/valid-palindrome/
 *
 * QUESTION
 * Check whether a string is a palindrome using recursion, ignoring case and every character that is not a letter or digit ("A man, a plan, a canal: Panama" is a palindrome).
 *
 * APPROACH
 * Clean the string once (keep letters/digits, lower-case), then recursively compare s[i] with s[n - 1 - i] until the middle.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q026_ValidPalindromeRecursion.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_ValidPalindromeRecursion {
    static boolean isPal(String s, int i) {
        if (i >= s.length() / 2) return true;
        if (s.charAt(i) != s.charAt(s.length() - 1 - i)) return false;
        return isPal(s, i + 1);
    }

    static boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) if (Character.isLetterOrDigit(c)) sb.append(Character.toLowerCase(c));
        return isPal(sb.toString(), 0);
    }

    public static void main(String[] args) {
        check(isPalindrome("A man, a plan, a canal: Panama"), true);
        check(isPalindrome("race a car"), false);
        check(isPalindrome(" "), true);
        check(isPalindrome("madam"), true);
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
