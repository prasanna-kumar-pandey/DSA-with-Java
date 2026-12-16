/*
 * Problem   : DIEHARD -DIE HARD
 * Sheets    : Love Babbar 450 #244 (Greedy)
 *
 * QUESTION
 * (SPOJ DIEHARD) Health H, armour A. Each time unit you are in one place: air (+3 H, +2 A), water (−5 H, −10 A) or fire (−20 H, +5 A). You may not stay in the same place two units in a row and die when H or A reaches ≤ 0. Maximise the time survived.
 *
 * APPROACH
 * Memoised recursion over (H, A, last place): try both allowed places and keep the best. Greedy insight (also checked): always go to air after water/fire, because air only helps.
 *
 * COMPLEXITY: Time O(H·A) states, Space O(H·A)
 *
 * Run: java Q031_DieHard.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q031_DieHard {
    static Map<Long, Integer> memo = new HashMap<>();
    static final int[] DH = {3, -5, -20}, DA = {2, -10, 5};

    static int best(int h, int a, int last) {
        long key = ((long) h * 100000 + a) * 3 + last;
        Integer m = memo.get(key);
        if (m != null) return m;
        int res = 0;
        for (int p = 0; p < 3; p++) {
            if (p == last) continue;
            int nh = h + DH[p], na = a + DA[p];
            if (nh > 0 && na > 0) res = Math.max(res, 1 + best(nh, na, p));
        }
        memo.put(key, res);
        return res;
    }

    static int survive(int h, int a) {
        int res = 0;
        for (int p = 0; p < 3; p++) if (h + DH[p] > 0 && a + DA[p] > 0) res = Math.max(res, 1 + best(h + DH[p], a + DA[p], p));
        return res;
    }

    static int greedy(int h, int a) {
        int t = 0;
        while (true) {
            h += 3; a += 2; t++;
            if (h > 5 && a > 10) { h -= 5; a -= 10; t++; }
            else if (h > 20) { h -= 20; a += 5; t++; }
            else return t;
        }
    }

    public static void main(String[] args) {
        check(survive(20, 8), 5);
        check(survive(2, 10), 1);
        check(survive(4, 4), 1);
        for (int h = 1; h <= 60; h += 7) for (int a = 1; a <= 60; a += 5) if (survive(h, a) != greedy(h, a)) throw new AssertionError(h + "," + a);
        System.out.println("  memoised search and the air-first greedy agree   [OK]");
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
