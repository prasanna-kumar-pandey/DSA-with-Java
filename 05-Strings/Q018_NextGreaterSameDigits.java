/*
 * Problem   : Find next greater number with same set of digits. [Very Very IMP]
 * Sheets    : Love Babbar 450 #61 (String)
 *
 * QUESTION
 * Given a number as a string, find the next greater number made of the same digits, or "not possible".
 *
 * APPROACH
 * Next permutation: find the rightmost i with d[i] < d[i+1]; swap d[i] with the smallest larger digit to its right; reverse the suffix after i. If no such i exists the digits are in descending order.
 *
 * COMPLEXITY: Time O(n), Space O(n)
 *
 * Run: java Q018_NextGreaterSameDigits.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q018_NextGreaterSameDigits {
    static String nextGreater(String num) {
        char[] d = num.toCharArray();
        int i = d.length - 2;
        while (i >= 0 && d[i] >= d[i + 1]) i--;
        if (i < 0) return "not possible";
        int j = d.length - 1;
        while (d[j] <= d[i]) j--;
        char t = d[i]; d[i] = d[j]; d[j] = t;
        for (int l = i + 1, r = d.length - 1; l < r; l++, r--) { t = d[l]; d[l] = d[r]; d[r] = t; }
        return new String(d);
    }

    public static void main(String[] args) {
        check(nextGreater("534976"), "536479");
        check(nextGreater("218765"), "251678");
        check(nextGreater("4321"), "not possible");
        check(nextGreater("1234"), "1243");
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
