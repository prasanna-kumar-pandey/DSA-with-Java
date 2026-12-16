/*
 * Problem   : Move all the negative elements to one side of the array
 * Sheets    : Love Babbar 450 #5 (Array)
 *
 * QUESTION
 * Move all negative numbers to the beginning of the array and the positives to the end (order not required), in place.
 *
 * APPROACH
 * Two pointers like a quicksort partition: `j` marks where the next negative goes; swap every negative found into position j.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q004_MoveNegativesOneSide.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q004_MoveNegativesOneSide {
    static void moveNegatives(int[] a) {
        int j = 0;
        for (int i = 0; i < a.length; i++)
            if (a[i] < 0) { int t = a[i]; a[i] = a[j]; a[j] = t; j++; }
    }

    static boolean ok(int[] a) {
        int i = 0;
        while (i < a.length && a[i] < 0) i++;
        while (i < a.length && a[i] >= 0) i++;
        return i == a.length;
    }

    public static void main(String[] args) {
        int[] a = {-12, 11, -13, -5, 6, -7, 5, -3, -6};
        moveNegatives(a);
        check(a, new int[]{-12, -13, -5, -7, -3, -6, 5, 6, 11});
        Random r = new Random(2);
        for (int t = 0; t < 200; t++) {
            int[] b = r.ints(r.nextInt(20), -10, 10).toArray(), sorted = b.clone();
            moveNegatives(b);
            int[] s2 = b.clone();
            Arrays.sort(sorted); Arrays.sort(s2);
            if (!ok(b) || !Arrays.equals(sorted, s2)) throw new AssertionError();
        }
        System.out.println("  200 random arrays partitioned correctly   [OK]");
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
