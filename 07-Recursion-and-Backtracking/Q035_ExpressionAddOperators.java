/*
 * Problem   : Expression Add Operators
 * Sheets    : Striver A2Z #178 (Step 7.3: Trying out all Combos / Hard)
 * Practice  : https://leetcode.com/problems/expression-add-operators/
 *
 * QUESTION
 * Insert the operators +, -, * between the digits of num so that the expression evaluates to target. Return all such expressions (no operands with leading zeros).
 *
 * APPROACH
 * Backtracking over where the next operand ends. Track the running value and the last operand so '*' can be applied with the right precedence: value - last + last * cur.
 *
 * COMPLEXITY: Time O(4ⁿ · n), Space O(n)
 *
 * Run: java Q035_ExpressionAddOperators.java
 *
 * Author: Prasanna Kumar Pandey
 */
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Q035_ExpressionAddOperators {
    static void solve(String num, int target, int pos, long value, long last, StringBuilder expr, List<String> out) {
        if (pos == num.length()) { if (value == target) out.add(expr.toString()); return; }
        int len = expr.length();
        for (int end = pos; end < num.length(); end++) {
            if (end > pos && num.charAt(pos) == '0') break;              // no leading zeros
            String part = num.substring(pos, end + 1);
            long cur = Long.parseLong(part);
            if (pos == 0) {
                expr.append(part);
                solve(num, target, end + 1, cur, cur, expr, out);
                expr.setLength(len);
            } else {
                expr.append('+').append(part);
                solve(num, target, end + 1, value + cur, cur, expr, out);
                expr.setLength(len);
                expr.append('-').append(part);
                solve(num, target, end + 1, value - cur, -cur, expr, out);
                expr.setLength(len);
                expr.append('*').append(part);
                solve(num, target, end + 1, value - last + last * cur, last * cur, expr, out);
                expr.setLength(len);
            }
        }
    }

    static List<String> addOperators(String num, int target) {
        List<String> out = new ArrayList<>();
        solve(num, target, 0, 0, 0, new StringBuilder(), out);
        Collections.sort(out);
        return out;
    }

    public static void main(String[] args) {
        check(addOperators("123", 6), List.of("1*2*3", "1+2+3"));
        check(addOperators("232", 8), List.of("2*3+2", "2+3*2"));
        check(addOperators("3456237490", 9191), List.of());
        check(addOperators("105", 5), List.of("1*0+5", "10-5"));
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
