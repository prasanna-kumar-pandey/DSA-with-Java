/*
 * Problem   : Find whether an array is a subset of another array
 * Sheets    : Love Babbar 450 #27 (Array)
 *
 * QUESTION
 * Is a2 a subset of a1 (every element of a2 present in a1, counting repetitions)?
 *
 * APPROACH
 * Count the elements of a1 in a HashMap; for each element of a2 decrement its count and fail if it is missing.
 *
 * COMPLEXITY: Time O(n + m), Space O(n)
 *
 * Run: java Q014_ArraySubsetOfAnother.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_ArraySubsetOfAnother {
    static boolean isSubset(int[] a1, int[] a2) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : a1) cnt.merge(x, 1, Integer::sum);
        for (int x : a2) {
            int c = cnt.getOrDefault(x, 0);
            if (c == 0) return false;
            cnt.put(x, c - 1);
        }
        return true;
    }

    public static void main(String[] args) {
        check(isSubset(new int[]{11, 1, 13, 21, 3, 7}, new int[]{11, 3, 7, 1}), true);
        check(isSubset(new int[]{1, 2, 3, 4, 5, 6}, new int[]{1, 2, 4}), true);
        check(isSubset(new int[]{10, 5, 2, 23, 19}, new int[]{19, 5, 3}), false);
        check(isSubset(new int[]{1, 2}, new int[]{2, 2}), false);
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
