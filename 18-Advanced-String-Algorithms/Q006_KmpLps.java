/*
 * Problem   : KMP algo / LPS(pi) array
 * Sheets    : Striver A2Z #451 (Step 18.1: Hard Problems) · Love Babbar 450 #65 (String)
 *
 * QUESTION
 * Build the LPS (prefix function, π) array and use KMP to find all occurrences of a pattern in a text.
 *
 * APPROACH
 * lps[i]: extend the previous border if the next characters match; otherwise fall back len = lps[len − 1] and retry. KMP search walks the text once, on a mismatch falling back in the pattern via lps instead of moving the text pointer back.
 *
 * COMPLEXITY: Time O(n + m), Space O(m)
 *
 * Run: java Q006_KmpLps.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q006_KmpLps {
    static int[] lps(String p) {
        int[] lps = new int[p.length()];
        for (int i = 1, len = 0; i < p.length(); ) {
            if (p.charAt(i) == p.charAt(len)) lps[i++] = ++len;
            else if (len > 0) len = lps[len - 1];
            else lps[i++] = 0;
        }
        return lps;
    }

    static List<Integer> kmp(String pat, String txt) {
        int[] lps = lps(pat);
        List<Integer> res = new ArrayList<>();
        for (int i = 0, j = 0; i < txt.length(); ) {
            if (txt.charAt(i) == pat.charAt(j)) {
                i++; j++;
                if (j == pat.length()) { res.add(i - j); j = lps[j - 1]; }
            } else if (j > 0) j = lps[j - 1];
            else i++;
        }
        return res;
    }

    public static void main(String[] args) {
        check(lps("aabaaab"), new int[]{0, 1, 0, 1, 2, 2, 3});
        check(lps("abcabcd"), new int[]{0, 0, 0, 1, 2, 3, 0});
        check(kmp("abab", "abababcabab"), List.of(0, 2, 7));
        check(kmp("aaa", "aaaaa"), List.of(0, 1, 2));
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
