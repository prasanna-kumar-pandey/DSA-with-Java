/*
 * Problem   : Reverse Pairs
 * Sheets    : Striver A2Z #75 (Step 3.3: Hard)
 * Practice  : https://leetcode.com/problems/reverse-pairs/
 *
 * QUESTION
 * Count the pairs (i, j) with i < j and a[i] > 2·a[j].
 *
 * APPROACH
 * Merge sort again, but count before merging: for each i in the left half move a pointer j in the right half while a[i] > 2·a[j] (use long). Because both halves are sorted, j never moves back, so counting is linear per level.
 *
 * COMPLEXITY: Time O(n log n), Space O(n)
 *
 * Run: java Q054_ReversePairs.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q054_ReversePairs {
    static int sortCount(int[] a, int lo, int hi, int[] tmp) {
        if (lo >= hi) return 0;
        int mid = (lo + hi) / 2;
        int c = sortCount(a, lo, mid, tmp) + sortCount(a, mid + 1, hi, tmp);
        int j = mid + 1;
        for (int i = lo; i <= mid; i++) {
            while (j <= hi && (long) a[i] > 2L * a[j]) j++;
            c += j - (mid + 1);
        }
        int i = lo, k = lo;
        j = mid + 1;
        while (i <= mid && j <= hi) tmp[k++] = a[i] <= a[j] ? a[i++] : a[j++];
        while (i <= mid) tmp[k++] = a[i++];
        while (j <= hi) tmp[k++] = a[j++];
        System.arraycopy(tmp, lo, a, lo, hi - lo + 1);
        return c;
    }

    static int reversePairs(int[] a) { int[] c = a.clone(); return sortCount(c, 0, c.length - 1, new int[c.length]); }

    static int brute(int[] a) { int c = 0; for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if ((long) a[i] > 2L * a[j]) c++; return c; }

    public static void main(String[] args) {
        check(reversePairs(new int[]{1, 3, 2, 3, 1}), 2);
        check(reversePairs(new int[]{2, 4, 3, 5, 1}), 3);
        check(reversePairs(new int[]{2147483647, 2147483647, 2147483647}), 0);
        Random r = new Random(11);
        for (int t = 0; t < 300; t++) {
            int[] a = r.ints(r.nextInt(40), -20, 20).toArray();
            if (reversePairs(a) != brute(a)) throw new AssertionError();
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
