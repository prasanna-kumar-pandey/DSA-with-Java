/*
 * Problem   : Sort array according to count of set bits
 * Sheets    : Love Babbar 450 #106 (Searching & Sorting)
 *
 * QUESTION
 * Sort an array in decreasing order of the number of set bits; elements with equal counts keep their original order.
 *
 * APPROACH
 * A stable sort with a comparator on Integer.bitCount, descending (Java's object sort is a stable merge sort / TimSort). Alternative: bucket the numbers by bit count 32 → 0.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q016_SortBySetBits.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_SortBySetBits {
    static Integer[] sortBySetBitCount(Integer[] a) {
        Integer[] b = a.clone();
        Arrays.sort(b, (x, y) -> Integer.bitCount(y) - Integer.bitCount(x));
        return b;
    }

    public static void main(String[] args) {
        check(sortBySetBitCount(new Integer[]{5, 2, 3, 9, 4, 6, 7, 15, 32}), new Integer[]{15, 7, 5, 3, 9, 6, 2, 4, 32});
        check(sortBySetBitCount(new Integer[]{1, 2, 3, 4, 5, 6}), new Integer[]{3, 5, 6, 1, 2, 4});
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
