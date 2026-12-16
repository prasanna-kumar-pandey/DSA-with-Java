/*
 * Problem   : Split the Binary string into two substring with equal 0’s and 1’s
 * Sheets    : Love Babbar 450 #58 (String)
 *
 * QUESTION
 * Split a binary string into the maximum number of consecutive substrings, each with equal numbers of 0s and 1s. Return the count, or -1 if impossible.
 *
 * APPROACH
 * Scan with a balance counter (+1 for '0', −1 for '1'); each time it returns to 0 a piece ends. If the total balance is not 0 the split is impossible.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q014_SplitBinaryEqual.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q014_SplitBinaryEqual {
    static int maxSubStr(String s) {
        int bal = 0, count = 0;
        for (char c : s.toCharArray()) {
            bal += c == '0' ? 1 : -1;
            if (bal == 0) count++;
        }
        return bal != 0 ? -1 : count;
    }

    public static void main(String[] args) {
        check(maxSubStr("0100110101"), 4);
        check(maxSubStr("0111100010"), 3);
        check(maxSubStr("0000000000"), -1);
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
