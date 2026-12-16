/*
 * Problem   : Lemonade Change
 * Sheets    : Striver A2Z #261 (Step 12.1: Easy Problems)
 * Practice  : https://leetcode.com/problems/lemonade-change/
 *
 * QUESTION
 * Lemonade costs 5. Customers pay with 5, 10 or 20 in order; you start with no change. Can you give everyone correct change?
 *
 * APPROACH
 * Count 5s and 10s. For 10 give a 5. For 20 prefer 10 + 5 (keeps 5s, which are more flexible), else 5 + 5 + 5.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q007_LemonadeChange.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q007_LemonadeChange {
    static boolean lemonadeChange(int[] bills) {
        int five = 0, ten = 0;
        for (int b : bills) {
            if (b == 5) five++;
            else if (b == 10) { if (five == 0) return false; five--; ten++; }
            else if (ten > 0 && five > 0) { ten--; five--; }
            else if (five >= 3) five -= 3;
            else return false;
        }
        return true;
    }

    public static void main(String[] args) {
        check(lemonadeChange(new int[]{5, 5, 5, 10, 20}), true);
        check(lemonadeChange(new int[]{5, 5, 10, 10, 20}), false);
        check(lemonadeChange(new int[]{10}), false);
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
