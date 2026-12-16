/*
 * Problem   : Majority Element (>n/2 times)
 * Sheets    : Striver A2Z #54 (Step 3.2: Medium) · Love Babbar 450 #97 (Searching & Sorting)
 * Practice  : https://leetcode.com/problems/majority-element/
 *
 * QUESTION
 * Find the element that appears more than n/2 times. (Return -1 if there is none — the GFG version does not guarantee one exists.)
 *
 * APPROACH
 * Moore's voting: keep a candidate and a count; same value → count++, different → count--, count 0 → take the new value as candidate. A majority element survives all cancellations. A second pass verifies it.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q033_MajorityElement.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q033_MajorityElement {
    static int majority(int[] a) {
        int cand = 0, count = 0;
        for (int x : a) {
            if (count == 0) { cand = x; count = 1; }
            else if (x == cand) count++;
            else count--;
        }
        int freq = 0;
        for (int x : a) if (x == cand) freq++;
        return freq > a.length / 2 ? cand : -1;
    }

    public static void main(String[] args) {
        check(majority(new int[]{3, 2, 3}), 3);
        check(majority(new int[]{2, 2, 1, 1, 1, 2, 2}), 2);
        check(majority(new int[]{3, 1, 3, 3, 2}), 3);
        check(majority(new int[]{1, 2, 3}), -1);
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
