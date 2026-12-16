/*
 * Problem   : Hashing In Strings | Theory
 * Sheets    : Striver A2Z #448 (Step 18.1: Hard Problems)
 *
 * QUESTION
 * Learn polynomial string hashing: compute prefix hashes so the hash of any substring can be obtained in O(1), and use it to compare substrings.
 *
 * APPROACH
 * h[i+1] = h[i]·B + s[i] (mod M); hash(l, r) = h[r] − h[l]·B^(r−l) (mod M). Two equal substrings always have equal hashes; unequal ones collide with probability ≈ 1/M (use a large prime M, or two moduli).
 *
 * COMPLEXITY: O(n) preprocessing, O(1) per substring hash
 *
 * Run: java Q003_StringHashing.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_StringHashing {
    static final long MOD = 1_000_000_007L, BASE = 131;
    static long[] h, pw;

    static void build(String s) {
        int n = s.length();
        h = new long[n + 1];
        pw = new long[n + 1];
        pw[0] = 1;
        for (int i = 0; i < n; i++) { h[i + 1] = (h[i] * BASE + s.charAt(i)) % MOD; pw[i + 1] = pw[i] * BASE % MOD; }
    }

    static long hash(int l, int r) { return ((h[r] - h[l] * pw[r - l]) % MOD + MOD) % MOD; }   // [l, r)

    public static void main(String[] args) {
        String s = "abracadabra";
        build(s);
        check(hash(0, 4) == hash(7, 11), true);           // "abra" == "abra"
        check(hash(0, 4) == hash(1, 5), false);           // "abra" vs "brac"
        Random r = new Random(2);
        for (int t = 0; t < 500; t++) {
            int a = r.nextInt(s.length()), b = r.nextInt(s.length()), len = r.nextInt(Math.min(s.length() - a, s.length() - b) + 1);
            boolean same = s.substring(a, a + len).equals(s.substring(b, b + len));
            if (same != (hash(a, a + len) == hash(b, b + len))) throw new AssertionError();
        }
        System.out.println("  500 random substring comparisons agree with equals()   [OK]");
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
