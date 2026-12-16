/*
 * Problem   : Minimum no. of operations required to make an array palindrome
 * Sheets    : Love Babbar 450 #34 (Array)
 *
 * QUESTION
 * An operation merges two adjacent elements into their sum. Find the minimum operations to make the array a palindrome.
 *
 * APPROACH
 * Two pointers from both ends. Equal → move both inward. Left smaller → merge it with its right neighbour (ops++); right smaller → merge it with its left neighbour.
 *
 * COMPLEXITY: Time O(n), Space O(1) (works on a copy)
 *
 * Run: java Q024_MinMergeOpsPalindrome.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q024_MinMergeOpsPalindrome {
    static int findMinOps(int[] arr) {
        long[] a = Arrays.stream(arr).asLongStream().toArray();
        int ops = 0;
        for (int i = 0, j = a.length - 1; i < j; ) {
            if (a[i] == a[j]) { i++; j--; }
            else if (a[i] < a[j]) { a[i + 1] += a[i]; i++; ops++; }
            else { a[j - 1] += a[j]; j--; ops++; }
        }
        return ops;
    }

    public static void main(String[] args) {
        check(findMinOps(new int[]{15, 4, 15}), 0);
        check(findMinOps(new int[]{1, 4, 5, 1}), 1);
        check(findMinOps(new int[]{11, 14, 15, 99}), 3);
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
