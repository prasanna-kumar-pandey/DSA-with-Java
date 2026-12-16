/*
 * Problem   : Second Largest Element in an Array without sorting
 * Sheets    : Striver A2Z #39 (Step 3.1: Easy)
 * Practice  : https://takeuforward.org/data-structure/find-second-smallest-and-second-largest-element-in-an-array/
 *
 * QUESTION
 * Find the second largest and second smallest distinct elements of an array without sorting. Return -1 if they do not exist.
 *
 * APPROACH
 * One pass with two variables: if x > largest, the old largest becomes second; else if x is between second and largest, update second. Equal values are skipped so the answer is distinct. Same idea mirrored for the smallest.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q003_SecondLargest.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q003_SecondLargest {
    static int secondLargest(int[] a) {
        long first = Long.MIN_VALUE, second = Long.MIN_VALUE;
        for (int x : a) {
            if (x > first) { second = first; first = x; }
            else if (x < first && x > second) second = x;
        }
        return second == Long.MIN_VALUE ? -1 : (int) second;
    }

    static int secondSmallest(int[] a) {
        long first = Long.MAX_VALUE, second = Long.MAX_VALUE;
        for (int x : a) {
            if (x < first) { second = first; first = x; }
            else if (x > first && x < second) second = x;
        }
        return second == Long.MAX_VALUE ? -1 : (int) second;
    }

    public static void main(String[] args) {
        check(secondLargest(new int[]{1, 2, 4, 7, 7, 5}), 5);
        check(secondSmallest(new int[]{1, 2, 4, 7, 7, 5}), 2);
        check(secondLargest(new int[]{10, 10, 10}), -1);
        check(secondLargest(new int[]{12, 35, 1, 10, 34, 1}), 34);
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
