/*
 * Problem   : Minimum number of bracket reversals needed to make an expression balanced
 * Sheets    : Striver A2Z #446 (Step 18.1: Hard Problems) · Love Babbar 450 #67 (String)
 * Practice  : https://leetcode.com/problems/minimum-add-to-make-parentheses-valid/
 *
 * QUESTION
 * A string of '{' and '}' must be made balanced by reversing brackets. Return the minimum reversals, or -1 if impossible (odd length).
 *
 * APPROACH
 * Cancel matched pairs with a counter; what remains is `close` unmatched '}' followed by `open` unmatched '{'. Each pair of the same kind needs one reversal, a mixed pair needs two: ceil(open/2) + ceil(close/2).
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q001_MinBracketReversals.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q001_MinBracketReversals {
    static int countRev(String s) {
        if (s.length() % 2 == 1) return -1;
        int open = 0, close = 0;
        for (char c : s.toCharArray()) {
            if (c == '{') open++;
            else if (open > 0) open--;
            else close++;
        }
        return (open + 1) / 2 + (close + 1) / 2;
    }

    public static void main(String[] args) {
        check(countRev("}{{}}{{{"), 3);
        check(countRev("{{}{{{}{{}}{{"), -1);
        check(countRev("{{{{"), 2);
        check(countRev("}{"), 2);
        check(countRev("{}"), 0);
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
