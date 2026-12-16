/*
 * Problem   : Reverse words in a given string / Palindrome Check
 * Sheets    : Striver A2Z #109 (Step 5.1: Basic and Easy String Problems) · Striver A2Z #122 (Step 5.2: Medium String Problems)
 * Practice  : https://leetcode.com/problems/reverse-words-in-a-string/
 *
 * QUESTION
 * (a) Reverse the order of words in a string; words are separated by one or more spaces, and the result must have single spaces and no leading/trailing spaces. (b) Check whether a string is a palindrome (reads the same both ways).
 *
 * APPROACH
 * (a) Scan from the end: skip spaces, find the word boundaries, append each word — O(n) without split. (The short way: `String.join(" ", reversed(s.trim().split("\\s+")))`.) (b) Two pointers from both ends moving inwards.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q003_ReverseWords.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_ReverseWords {
    static String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        int i = s.length() - 1;
        while (i >= 0) {
            while (i >= 0 && s.charAt(i) == ' ') i--;
            if (i < 0) break;
            int end = i;
            while (i >= 0 && s.charAt(i) != ' ') i--;
            if (sb.length() > 0) sb.append(' ');
            sb.append(s, i + 1, end + 1);
        }
        return sb.toString();
    }

    static boolean isPalindrome(String s) {
        for (int l = 0, r = s.length() - 1; l < r; l++, r--) if (s.charAt(l) != s.charAt(r)) return false;
        return true;
    }

    public static void main(String[] args) {
        check(reverseWords("the sky is blue"), "blue is sky the");
        check(reverseWords("  hello world  "), "world hello");
        check(reverseWords("a good   example"), "example good a");
        check(isPalindrome("abba"), true);
        check(isPalindrome("abc"), false);
        check(isPalindrome(""), true);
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
