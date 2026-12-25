/*
 * Problem   : Maximum Nesting Depth of Parenthesis
 * Sheets    : Striver A2Z #116 (Step 5.2: Medium String Problems)
 * Practice  : https://leetcode.com/problems/maximum-nesting-depth-of-the-parentheses/
 *
 * QUESTION
 * Return the maximum nesting depth of the parentheses in a valid expression like "(1+(2*3)+((8)/4))+1" (answer 3).
 *
 * APPROACH
 * Count +1 on '(' and -1 on ')', keeping the maximum.
 *
 * COMPLEXITY: Time O(n), Space O(1)
 *
 * Run: java Q017_MaxNestingDepthParentheses.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q017_MaxNestingDepthParentheses {
    static int maxDepth(String s) {
        int d = 0, best = 0;
        for (char c : s.toCharArray()) {
            if (c == '(') best = Math.max(best, ++d);
            else if (c == ')') d--;
        }
        return best;
    }

    public static void main(String[] args) {
        check(maxDepth("(1+(2*3)+((8)/4))+1"), 3);
        check(maxDepth("(1)+((2))+(((3)))"), 3);
        check(maxDepth("1+2"), 0);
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
