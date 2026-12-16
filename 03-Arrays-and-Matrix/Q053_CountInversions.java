/*
 * Problem   : Count Inversions
 * Sheets    : Striver A2Z #74 (Step 3.3: Hard) · Love Babbar 450 #16 (Array) · Love Babbar 450 #123 (Searching & Sorting)
 * Practice  : https://takeuforward.org/data-structure/count-inversions-in-an-array/
 *
 * QUESTION
 * Count the pairs (i, j) with i < j and a[i] > a[j].
 *
 * APPROACH
 * Merge sort: while merging two sorted halves, when an element from the right half is placed before left[i], it is smaller than all remaining left elements, so add (mid - i + 1). Brute force is O(n²).
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q053_CountInversions.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q053_CountInversions {
    static long sortCount(int[] a, int lo, int hi, int[] tmp) {
        if (lo >= hi) return 0;
        int mid = (lo + hi) / 2;
        long c = sortCount(a, lo, mid, tmp) + sortCount(a, mid + 1, hi, tmp);
        int i = lo, j = mid + 1, k = lo;
        while (i <= mid && j <= hi) {
            if (a[i] <= a[j]) tmp[k++] = a[i++];
            else { c += mid - i + 1; tmp[k++] = a[j++]; }
        }
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        System.arraycopy(tmp, lo, a, lo, hi - lo + 1);
        return c;
    }

    static long inversions(int[] a) { int[] c = a.clone(); return sortCount(c, 0, c.length - 1, new int[c.length]); }

    static long brute(int[] a) { long c = 0; for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if (a[i] > a[j]) c++; return c; }

    public static void main(String[] args) {
        check(inversions(new int[]{2, 4, 1, 3, 5}), 3L);
        check(inversions(new int[]{5, 4, 3, 2, 1}), 10L);
        check(inversions(new int[]{1, 2, 3}), 0L);
        Random r = new Random(10);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(40), 0, 20).toArray();
            if (inversions(a) != brute(a)) throw new AssertionError();
        }
        System.out.println("  300 random tests match the brute force   [OK]");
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
