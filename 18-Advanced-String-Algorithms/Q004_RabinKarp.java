/*
 * Problem   : Rabin Karp
 * Sheets    : Striver A2Z #449 (Step 18.1: Hard Problems) · Love Babbar 450 #64 (String)
 *
 * QUESTION
 * Return all starting indexes where pattern occurs in text (Rabin-Karp).
 *
 * APPROACH
 * Hash the pattern and the first window; slide: remove the leading character's contribution, multiply by the base, add the new character. On equal hashes confirm with a direct comparison.
 *
 * COMPLEXITY: Average O(n + m), worst O(n·m) with many collisions
 *
 * Run: java Q004_RabinKarp.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_RabinKarp {
    static List<Integer> search(String pat, String txt) {
        List<Integer> res = new ArrayList<>();
        int m = pat.length(), n = txt.length();
        if (m > n) return res;
        long mod = 1_000_000_007L, base = 256, high = 1;
        for (int i = 1; i < m; i++) high = high * base % mod;
        long hp = 0, ht = 0;
        for (int i = 0; i < m; i++) { hp = (hp * base + pat.charAt(i)) % mod; ht = (ht * base + txt.charAt(i)) % mod; }
        for (int i = 0; ; i++) {
            if (hp == ht && txt.regionMatches(i, pat, 0, m)) res.add(i);
            if (i + m >= n) break;
            ht = ((ht - txt.charAt(i) * high % mod + mod) * base + txt.charAt(i + m)) % mod;
        }
        return res;
    }

    public static void main(String[] args) {
        check(search("geek", "geeksforgeeks"), List.of(0, 8));
        check(search("aa", "aaaa"), List.of(0, 1, 2));
        check(search("xyz", "abc"), List.of());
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
