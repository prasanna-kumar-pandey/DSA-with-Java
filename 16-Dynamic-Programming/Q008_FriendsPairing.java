/*
 * Problem   : Friends Pairing Problem
 * Sheets    : Love Babbar 450 #387 (Dynamic Programming)
 *
 * QUESTION
 * Each of n friends stays single or pairs up with one other friend. Count the arrangements (mod 1e9+7).
 *
 * APPROACH
 * Friend n stays single (f(n−1) ways) or pairs with one of the other n−1 friends (n−1)·f(n−2).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q008_FriendsPairing.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q008_FriendsPairing {
    static long countFriendsPairings(int n) {
        long mod = 1_000_000_007L, a = 1, b = 1;          // f(0), f(1)
        for (int i = 2; i <= n; i++) { long c = (b + (long) (i - 1) * a) % mod; a = b; b = c; }
        return b;
    }

    public static void main(String[] args) {
        check(countFriendsPairings(2), 2L);
        check(countFriendsPairings(3), 4L);
        check(countFriendsPairings(4), 10L);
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
