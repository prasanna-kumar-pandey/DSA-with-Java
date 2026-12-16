/*
 * Problem   : Armstrong Numbers
 * Sheets    : Striver A2Z #16 (Step 1.4: Know Basic Maths)
 * Practice  : https://leetcode.com/problems/armstrong-number/
 *
 * QUESTION
 * A k-digit number is an Armstrong number if the sum of its digits each raised to the power k equals the number (e.g. 153 = 1³ + 5³ + 3³). Check a number, and list all Armstrong numbers below 10000.
 *
 * APPROACH
 * Count the digits k, then sum digit^k over all digits and compare.
 *
 * COMPLEXITY: Time O(log n) per number, Space O(1)
 *
 * Run: java Q016_ArmstrongNumber.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q016_ArmstrongNumber {
    static boolean isArmstrong(int n) {
        int k = String.valueOf(n).length();
        long sum = 0;
        for (int x = n; x > 0; x /= 10) sum += (long) Math.pow(x % 10, k);
        return sum == n;
    }

    public static void main(String[] args) {
        check(isArmstrong(153), true);
        check(isArmstrong(370), true);
        check(isArmstrong(9474), true);
        check(isArmstrong(123), false);
        List<Integer> all = new ArrayList<>();
        for (int i = 1; i < 10000; i++) if (isArmstrong(i)) all.add(i);
        check(all, List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 153, 370, 371, 407, 1634, 8208, 9474));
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
