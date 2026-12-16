/*
 * Problem   : Minimum Window Substring
 * Sheets    : Striver A2Z #239 (Step 10.2: Hard Problems) · Love Babbar 450 #83 (String)
 * Practice  : https://leetcode.com/problems/minimum-window-substring/
 *
 * QUESTION
 * Return the smallest substring of s that contains every character of t (with multiplicity), or "".
 *
 * APPROACH
 * need[c] counts what t requires; `missing` = total characters still needed. Expand r (decrementing need; if it was positive, missing--). When missing == 0, shrink l as far as possible, record the window, then release s[l] and continue.
 *
 * COMPLEXITY: Time O(|s| + |t|), Space O(charset)
 *
 * Run: java Q011_MinimumWindowSubstring.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q011_MinimumWindowSubstring {
    static String minWindow(String s, String t) {
        int[] need = new int[128];
        for (char c : t.toCharArray()) need[c]++;
        int missing = t.length(), l = 0, bestL = 0, bestLen = Integer.MAX_VALUE;
        for (int r = 0; r < s.length(); r++) {
            if (need[s.charAt(r)]-- > 0) missing--;
            while (missing == 0) {
                if (r - l + 1 < bestLen) { bestLen = r - l + 1; bestL = l; }
                if (++need[s.charAt(l++)] > 0) missing++;
            }
        }
        return bestLen == Integer.MAX_VALUE ? "" : s.substring(bestL, bestL + bestLen);
    }

    public static void main(String[] args) {
        check(minWindow("ADOBECODEBANC", "ABC"), "BANC");
        check(minWindow("a", "a"), "a");
        check(minWindow("a", "aa"), "");
        check(minWindow("timetopractice", "toc"), "toprac");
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
