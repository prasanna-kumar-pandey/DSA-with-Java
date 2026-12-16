/*
 * Problem   : Postfix to Infix
 * Sheets    : Striver A2Z #209 (Step 9.2: Prefix, Infix, PostFix Conversion Problems)
 *
 * QUESTION
 * Convert a postfix expression to fully parenthesised infix.
 *
 * APPROACH
 * Scan left to right; on an operator pop b then a and push "(a op b)".
 *
 * COMPLEXITY: Time O(n²) with strings, Space O(n)
 *
 * Run: java Q025_PostfixToInfix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q025_PostfixToInfix {
    static String postfixToInfix(String s) {
        Deque<String> st = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) st.push(String.valueOf(c));
            else { String b = st.pop(), a = st.pop(); st.push("(" + a + c + b + ")"); }
        }
        return st.pop();
    }

    public static void main(String[] args) {
        check(postfixToInfix("ab*c+"), "((a*b)+c)");
        check(postfixToInfix("ab+c*"), "((a+b)*c)");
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
