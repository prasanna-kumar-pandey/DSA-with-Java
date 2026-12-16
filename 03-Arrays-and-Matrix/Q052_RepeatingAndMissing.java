/*
 * Problem   : Find the repeating and missing number
 * Sheets    : Striver A2Z #73 (Step 3.3: Hard) · Love Babbar 450 #96 (Searching & Sorting)
 * Practice  : https://takeuforward.org/data-structure/find-the-repeating-and-missing-numbers/
 *
 * QUESTION
 * An array of size n holds numbers 1..n; one number appears twice and one is missing. Return [repeating, missing].
 *
 * APPROACH
 * Maths: let S = sum - n(n+1)/2 = x - y and S2 = sumSquares - Σi² = x² - y², so x + y = S2 / S. Solve for x (repeating) and y (missing). Use long. (XOR + bit-split or a count array also work.)
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q052_RepeatingAndMissing.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q052_RepeatingAndMissing {
    static int[] find(int[] a) {
        long n = a.length;
        long s = 0, s2 = 0;
        for (int v : a) { s += v; s2 += (long) v * v; }
        long diff = s - n * (n + 1) / 2;                       // x - y
        long sqDiff = s2 - n * (n + 1) * (2 * n + 1) / 6;      // x^2 - y^2
        long sum = sqDiff / diff;                              // x + y
        long x = (diff + sum) / 2, y = sum - x;
        return new int[]{(int) x, (int) y};
    }

    static int[] byCounting(int[] a) {
        int[] cnt = new int[a.length + 1];
        int rep = -1, miss = -1;
        for (int v : a) cnt[v]++;
        for (int i = 1; i <= a.length; i++) { if (cnt[i] == 2) rep = i; if (cnt[i] == 0) miss = i; }
        return new int[]{rep, miss};
    }

    public static void main(String[] args) {
        check(find(new int[]{3, 1, 2, 5, 3}), new int[]{3, 4});
        check(find(new int[]{1, 1}), new int[]{1, 2});
        check(find(new int[]{2, 2}), new int[]{2, 1});
        Random r = new Random(9);
        for (int t = 0; t < 200; t++) {
            int n = r.nextInt(50) + 2;
            List<Integer> l = new ArrayList<>();
            for (int i = 1; i <= n; i++) l.add(i);
            int miss = r.nextInt(n) + 1, rep;
            do rep = r.nextInt(n) + 1; while (rep == miss);
            l.set(l.indexOf(miss), rep);
            Collections.shuffle(l, r);
            int[] a = l.stream().mapToInt(Integer::intValue).toArray();
            if (!Arrays.equals(find(a), new int[]{rep, miss}) || !Arrays.equals(byCounting(a), new int[]{rep, miss})) throw new AssertionError();
        }
        System.out.println("  200 random arrays solved correctly   [OK]");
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
