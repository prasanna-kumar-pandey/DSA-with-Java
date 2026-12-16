/*
 * Problem   : Three way partitioning of an array around a given value
 * Sheets    : Love Babbar 450 #32 (Array)
 *
 * QUESTION
 * Partition the array around a range [lo, hi]: all elements smaller than lo first, then elements inside the range, then elements greater than hi (order within groups does not matter).
 *
 * APPROACH
 * Dutch national flag: pointers low, mid, high. a[mid] < lo → swap to low; a[mid] > hi → swap to high (do not advance mid); otherwise advance mid.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q020_ThreeWayPartition.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q020_ThreeWayPartition {
    static void threeWayPartition(int[] a, int lo, int hi) {
        int low = 0, mid = 0, high = a.length - 1;
        while (mid <= high) {
            if (a[mid] < lo) { int t = a[mid]; a[mid++] = a[low]; a[low++] = t; }
            else if (a[mid] > hi) { int t = a[mid]; a[mid] = a[high]; a[high--] = t; }
            else mid++;
        }
    }

    static boolean ok(int[] a, int lo, int hi) {
        int i = 0;
        while (i < a.length && a[i] < lo) i++;
        while (i < a.length && a[i] >= lo && a[i] <= hi) i++;
        while (i < a.length && a[i] > hi) i++;
        return i == a.length;
    }

    public static void main(String[] args) {
        int[] a = {1, 14, 5, 20, 4, 2, 54, 20, 87, 98, 3, 1, 32};
        threeWayPartition(a, 14, 20);
        check(ok(a, 14, 20), true);
        Random r = new Random(4);
        for (int t = 0; t < 300; t++) {
            int[] b = r.ints(r.nextInt(25), 0, 30).toArray();
            int lo = r.nextInt(30), hi = lo + r.nextInt(10);
            threeWayPartition(b, lo, hi);
            if (!ok(b, lo, hi)) throw new AssertionError();
        }
        System.out.println("  300 random partitions verified   [OK]");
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
