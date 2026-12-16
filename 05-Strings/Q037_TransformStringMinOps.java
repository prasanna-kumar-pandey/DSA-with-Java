/*
 * Problem   : Transform One String to Another using Minimum Number of Given Operation
 * Sheets    : Love Babbar 450 #87 (String)
 *
 * QUESTION
 * In one operation you may pick any character of A and move it to the front. Find the minimum operations to turn A into B (-1 if impossible).
 *
 * APPROACH
 * They must be anagrams. Characters never moved keep their order and must form a suffix of B. Scan both from the end: when A[i] matches the current end of B, it stays (move j left); otherwise A[i] must be moved (count it).
 *
 * COMPLEXITY: Time O(n), Space O(alphabet)
 *
 * Run: java Q037_TransformStringMinOps.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q037_TransformStringMinOps {
    static int transform(String a, String b) {
        if (a.length() != b.length()) return -1;
        int[] cnt = new int[256];
        for (int i = 0; i < a.length(); i++) { cnt[a.charAt(i)]++; cnt[b.charAt(i)]--; }
        for (int c : cnt) if (c != 0) return -1;
        int res = 0;
        for (int i = a.length() - 1, j = b.length() - 1; i >= 0; i--) {
            if (a.charAt(i) == b.charAt(j)) j--; else res++;
        }
        return res;
    }

    public static void main(String[] args) {
        check(transform("EACBD", "EABCD"), 3);
        check(transform("ABD", "BAD"), 1);
        check(transform("abc", "abd"), -1);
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
