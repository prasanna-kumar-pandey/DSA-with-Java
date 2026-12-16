/*
 * Problem   : Leaders in an Array problem
 * Sheets    : Striver A2Z #60 (Step 3.2: Medium)
 * Practice  : https://takeuforward.org/data-structure/leaders-in-an-array/
 *
 * QUESTION
 * An element is a leader if it is greater than every element to its right (the last element is always a leader). Return the leaders in their original order.
 *
 * APPROACH
 * Scan from the right keeping the maximum seen so far; an element greater than that maximum is a leader. Reverse at the end to restore the order.
 *
 * COMPLEXITY: Time O(n), Space O(1) apart from the output
 *
 * Run: java Q039_LeadersInArray.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q039_LeadersInArray {
    static List<Integer> leaders(int[] a) {
        List<Integer> res = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for (int i = a.length - 1; i >= 0; i--) {
            if (a[i] > max) { res.add(a[i]); max = a[i]; }
        }
        Collections.reverse(res);
        return res;
    }

    public static void main(String[] args) {
        check(leaders(new int[]{10, 22, 12, 3, 0, 6}), List.of(22, 12, 6));
        check(leaders(new int[]{16, 17, 4, 3, 5, 2}), List.of(17, 5, 2));
        check(leaders(new int[]{1, 2, 3}), List.of(3));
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
