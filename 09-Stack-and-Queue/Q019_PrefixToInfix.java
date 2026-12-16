/*
 * Problem   : Prefix to Infix Conversion
 * Sheets    : Striver A2Z #206 (Step 9.2: Prefix, Infix, PostFix Conversion Problems)
 *
 * QUESTION
 * Convert a prefix expression to a fully parenthesised infix expression.
 *
 * APPROACH
 * Scan from right to left; push operands; for an operator pop two strings a (first) and b and push "(a op b)".
 *
 * COMPLEXITY: Time O(n²) due to string concatenation (O(n) with ropes), Space O(n)
 *
 * Run: java Q019_PrefixToInfix.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q019_PrefixToInfix {
    static String prefixToInfix(String s) {
        Deque<String> st = new ArrayDeque<>();
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (Character.isLetterOrDigit(c)) st.push(String.valueOf(c));
            else { String a = st.pop(), b = st.pop(); st.push("(" + a + c + b + ")"); }
        }
        return st.pop();
    }

    public static void main(String[] args) {
        check(prefixToInfix("*-A/BC-/AKL"), "((A-(B/C))*((A/K)-L))");
        check(prefixToInfix("+ab"), "(a+b)");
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
