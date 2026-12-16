/*
 * Problem   : Fnd xor of numbers from L to R
 * Sheets    : Striver A2Z #190 (Step 8.2: Interview Problems)
 *
 * QUESTION
 * Compute L ^ (L+1) ^ … ^ R.
 *
 * APPROACH
 * XOR from 1 to n follows a cycle of 4: n % 4 == 0 → n, 1 → 1, 2 → n + 1, 3 → 0. Then XOR(L..R) = f(R) ^ f(L - 1).
 *
 * COMPLEXITY: O(1)
 *
 * Run: java Q014_XorLToR.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_XorLToR {
    static long xorUpTo(long n) {
        switch ((int) (n % 4)) {
            case 0: return n;
            case 1: return 1;
            case 2: return n + 1;
            default: return 0;
        }
    }

    static long xorRange(long l, long r) { return xorUpTo(r) ^ xorUpTo(l - 1); }

    public static void main(String[] args) {
        check(xorRange(3, 5), 2L);                     // 3 ^ 4 ^ 5
        check(xorRange(1, 3), 0L);
        long brute = 0;
        for (int i = 17; i <= 1000; i++) brute ^= i;
        check(xorRange(17, 1000), brute);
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
