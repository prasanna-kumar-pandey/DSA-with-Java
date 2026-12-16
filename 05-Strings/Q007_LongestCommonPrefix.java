/*
 * Problem   : Longest Common Prefix
 * Sheets    : Striver A2Z #111 (Step 5.1: Basic and Easy String Problems) · Love Babbar 450 #73 (String)
 * Practice  : https://leetcode.com/problems/longest-common-prefix/
 *
 * QUESTION
 * Return the longest common prefix of an array of strings ("" if none).
 *
 * APPROACH
 * Sort the strings; the common prefix of the whole list is the common prefix of the first and last string in sorted order. (Vertical scanning over all strings also works in O(total length).)
 *
 * COMPLEXITY: Time O(n·L·log n) with sorting, Space O(1) extra
 *
 * Run: java Q007_LongestCommonPrefix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_LongestCommonPrefix {
    static String lcp(String[] strs) {
        String[] s = strs.clone();
        Arrays.sort(s);
        String a = s[0], b = s[s.length - 1];
        int i = 0;
        while (i < a.length() && i < b.length() && a.charAt(i) == b.charAt(i)) i++;
        return a.substring(0, i);
    }

    public static void main(String[] args) {
        check(lcp(new String[]{"flower", "flow", "flight"}), "fl");
        check(lcp(new String[]{"dog", "racecar", "car"}), "");
        check(lcp(new String[]{"geeksforgeeks", "geeks", "geek", "geezer"}), "gee");
        check(lcp(new String[]{"alone"}), "alone");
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
