/*
 * Problem   : Find the Union and intersection of two sorted arrays
 * Sheets    : Striver A2Z #46 (Step 3.1: Easy) · Love Babbar 450 #6 (Array)
 * Practice  : https://takeuforward.org/data-structure/union-of-two-sorted-arrays/
 *
 * QUESTION
 * Given two sorted arrays (they may contain duplicates), return their union and their intersection, both sorted and without duplicates in the union.
 *
 * APPROACH
 * Two pointers like the merge step: take the smaller head (skipping a value equal to the last one added) for the union; for the intersection advance the smaller pointer and record equal heads. A TreeSet gives the union in O((n+m) log(n+m)).
 *
 * COMPLEXITY: Time O(n + m), Space O(1) apart from the output
 *
 * Run: java Q017_UnionIntersectionSorted.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_UnionIntersectionSorted {
    static List<Integer> union(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length || j < b.length) {
            int v;
            if (j == b.length || (i < a.length && a[i] <= b[j])) v = a[i++];
            else v = b[j++];
            if (res.isEmpty() || res.get(res.size() - 1) != v) res.add(v);
        }
        return res;
    }

    static List<Integer> intersection(int[] a, int[] b) {
        List<Integer> res = new ArrayList<>();
        int i = 0, j = 0;
        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) i++;
            else if (a[i] > b[j]) j++;
            else {
                if (res.isEmpty() || res.get(res.size() - 1) != a[i]) res.add(a[i]);
                i++;
                j++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5}, b = {2, 3, 4, 4, 5};
        check(union(a, b), List.of(1, 2, 3, 4, 5));
        int[] c = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10}, d = {2, 3, 4, 4, 5, 11, 12};
        check(union(c, d), List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12));
        check(intersection(new int[]{1, 2, 2, 3, 3, 4, 5, 6}, new int[]{2, 3, 3, 5, 6, 6, 7}), List.of(2, 3, 5, 6));
        check(intersection(new int[]{1, 2}, new int[]{3, 4}), List.of());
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
