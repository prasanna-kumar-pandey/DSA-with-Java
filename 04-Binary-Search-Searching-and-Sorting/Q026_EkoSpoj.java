/*
 * Problem   : EKOSPOJ:
 * Sheets    : Love Babbar 450 #115 (Searching & Sorting)
 *
 * QUESTION
 * (SPOJ EKO) A sawblade at height H cuts every tree taller than H, giving h − H wood each. Find the highest H that still gives at least M wood.
 *
 * APPROACH
 * The wood obtained decreases as H grows → binary search the largest H with wood(H) ≥ M.
 *
 * COMPLEXITY: Time O(n log max), Space O(1)
 *
 * Run: java Q026_EkoSpoj.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q026_EkoSpoj {
    static long wood(int[] h, long H) { long s = 0; for (int x : h) if (x > H) s += x - H; return s; }

    static long maxHeight(int[] h, long m) {
        long lo = 0, hi = Arrays.stream(h).max().getAsInt();
        while (lo < hi) {
            long mid = (lo + hi + 1) / 2;
            if (wood(h, mid) >= m) lo = mid; else hi = mid - 1;
        }
        return lo;
    }

    public static void main(String[] args) {
        check(maxHeight(new int[]{20, 15, 10, 17}, 7), 15L);
        check(maxHeight(new int[]{4, 42, 40, 26, 46}, 20), 36L);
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
