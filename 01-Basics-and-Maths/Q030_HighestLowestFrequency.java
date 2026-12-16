/*
 * Problem   : Find the highest/lowest frequency element
 * Sheets    : Striver A2Z #30 (Step 1.6: Learn Basic Hashing)
 *
 * QUESTION
 * Find the element with the highest frequency and the element with the lowest frequency in an array (on ties, return the smaller element).
 *
 * APPROACH
 * Build a frequency map in one pass, then scan the map once keeping the best candidates.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q030_HighestLowestFrequency.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q030_HighestLowestFrequency {
    static int[] highestLowest(int[] a) {
        Map<Integer, Integer> f = new HashMap<>();
        for (int x : a) f.merge(x, 1, Integer::sum);
        int hi = 0, lo = 0, hiF = -1, loF = Integer.MAX_VALUE;
        for (var e : f.entrySet()) {
            int v = e.getKey(), c = e.getValue();
            if (c > hiF || (c == hiF && v < hi)) { hi = v; hiF = c; }
            if (c < loF || (c == loF && v < lo)) { lo = v; loF = c; }
        }
        return new int[]{hi, lo};
    }

    public static void main(String[] args) {
        check(highestLowest(new int[]{10, 5, 10, 15, 10, 5}), new int[]{10, 15});
        check(highestLowest(new int[]{2, 2, 3, 4, 4, 2}), new int[]{2, 3});
        check(highestLowest(new int[]{7}), new int[]{7, 7});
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
