/*
 * Problem   : Find Maximum number possible by doing at-most K swaps
 * Sheets    : Love Babbar 450 #266 (BackTracking)
 *
 * QUESTION
 * Find the largest number obtainable from a digit string by at most k swaps of two digits.
 *
 * APPROACH
 * Backtracking: at position i find the maximum digit in the suffix; if it is larger than s[i], try swapping it with each occurrence of that maximum (using one swap) and recurse; if s[i] is already the maximum, move on without spending a swap.
 *
 * COMPLEXITY: Time O(n^k) worst, much less in practice; Space O(n)
 *
 * Run: java Q010_MaxNumberKSwaps.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q010_MaxNumberKSwaps {
    static String best;

    static void solve(char[] s, int k, int i) {
        if (k == 0 || i == s.length) return;
        char mx = s[i];
        for (int j = i + 1; j < s.length; j++) if (s[j] > mx) mx = s[j];
        if (mx == s[i]) { solve(s, k, i + 1); return; }
        for (int j = s.length - 1; j > i; j--) {
            if (s[j] != mx) continue;
            char t = s[i]; s[i] = s[j]; s[j] = t;
            String cur = new String(s);
            if (cur.compareTo(best) > 0) best = cur;
            solve(s, k - 1, i + 1);
            t = s[i]; s[i] = s[j]; s[j] = t;
        }
    }

    static String findMaximumNum(String str, int k) { best = str; solve(str.toCharArray(), k, 0); return best; }

    public static void main(String[] args) {
        check(findMaximumNum("1234567", 4), "7654321");
        check(findMaximumNum("3435335", 3), "5543333");
        check(findMaximumNum("1034", 2), "4301");
        check(findMaximumNum("4577", 1), "7574");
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
